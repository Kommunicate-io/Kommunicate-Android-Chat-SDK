package io.kommunicate.ui.conversation;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import io.kommunicate.commons.file.FileUtils;
import io.kommunicate.commons.file.MediaPicker;
import io.kommunicate.ui.CustomizationSettings;
import io.kommunicate.ui.R;
import io.kommunicate.ui.conversation.fragment.ConversationFragment;
import io.kommunicate.ui.kommunicate.KmAttachmentsController;
import io.kommunicate.ui.kommunicate.callbacks.PrePostUIMethods;
import io.kommunicate.ui.kommunicate.views.KmToast;

/**
 * Attachment flow of the conversation screen:
 * the attachment button opens the system picker directly.
 * One file is shown above the message box, so the typed text is sent as its caption.
 * Several files are sent as soon as the picker returns (its own Select button is the confirmation);
 * any text is sent later as a normal message.
 */
public class KmAttachmentSendFlow {

    private static final int MIN_MULTI_SELECTION = 2;

    private final ComponentActivity activity;
    private final CustomizationSettings customizationSettings;
    private final KmAttachmentsController attachmentsController;
    private final ConversationUIService conversationUIService;
    private final ActivityResultLauncher<Intent> filePicker;
    private final ActivityResultLauncher<PickVisualMediaRequest> mediaPicker;

    /**
     * Must be created before the activity is started (in onCreate), as it registers activity result launchers.
     */
    public KmAttachmentSendFlow(ComponentActivity activity, CustomizationSettings customizationSettings,
                                KmAttachmentsController attachmentsController, ConversationUIService conversationUIService) {
        this.activity = activity;
        this.customizationSettings = customizationSettings;
        this.attachmentsController = attachmentsController;
        this.conversationUIService = conversationUIService;

        filePicker = activity.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null) {
                return;
            }
            onFilesPicked(urisFrom(result.getData()));
        });
        mediaPicker = activity.registerForActivityResult(
                new ActivityResultContracts.PickMultipleVisualMedia(getMaxAttachments()), this::onFilesPicked);
    }

    /**
     * Opens the system picker, allowing one or more files.
     */
    public void open() {
        FileUtils.GalleryFilterOptions filterOptions = attachmentsController.getFilterOptions(customizationSettings);
        switch (filterOptions) {
            case AUDIO_ONLY:
                filePicker.launch(MediaPicker.INSTANCE.createAudioFilesPickerIntent(true, activity.getString(R.string.select_file)));
                break;
            case IMAGE_VIDEO:
            case IMAGE_ONLY:
            case VIDEO_ONLY:
                MediaPicker.INSTANCE.createMediaPickerIntent(mediaPicker, filterOptions);
                break;
            case ALL_FILES:
            default:
                filePicker.launch(MediaPicker.INSTANCE.createAllFilesPickerIntent(true, activity.getString(R.string.select_file)));
                break;
        }
    }

    private int getMaxAttachments() {
        return Math.max(MIN_MULTI_SELECTION, Math.min(customizationSettings.getMaxAttachmentAllowed(),
                KmAttachmentsController.NO_OF_MULTI_SELECTIONS_ALLOWED));
    }

    private static List<Uri> urisFrom(Intent data) {
        List<Uri> uris = new ArrayList<>();
        ClipData clipData = data.getClipData();
        if (clipData != null) {
            for (int index = 0; index < clipData.getItemCount(); index++) {
                Uri uri = clipData.getItemAt(index).getUri();
                if (uri != null) {
                    uris.add(uri);
                }
            }
        } else if (data.getData() != null) {
            uris.add(data.getData());
        }
        return uris;
    }

    private void onFilesPicked(List<Uri> uris) {
        if (uris == null || uris.isEmpty() || activity.isFinishing()) {
            return;
        }
        if (uris.size() > getMaxAttachments()) {
            KmToast.error(activity, R.string.max_attachment_warning, Toast.LENGTH_SHORT).show();
            return;
        }
        if (uris.size() == 1) {
            prepareSingleFile(uris.get(0));
        } else {
            sendFiles(uris);
        }
    }

    /**
     * Copies the file and shows it above the message box; the message typed there becomes its caption.
     */
    private void prepareSingleFile(final Uri uri) {
        final String fileName = FileUtils.getFileName(activity, uri);
        final String mimeType = FileUtils.getMimeTypeByContentUriOrOther(activity, uri);
        final long fileSize = getFileSize(uri);
        int returnCode = attachmentsController.processFile(uri, customizationSettings, new ProgressPrePost() {
            @Override
            public void postTaskUIMethod(Uri selectedUri, boolean completed, File file) {
                super.postTaskUIMethod(selectedUri, completed, file);
                ConversationFragment fragment = conversationUIService.getConversationFragment();
                if (fragment == null || !isUsable(completed, file)) {
                    KmToast.error(activity, R.string.info_file_attachment_error, Toast.LENGTH_SHORT).show();
                    return;
                }
                fragment.showAttachmentPreview(file, mimeType, fileName, fileSize);
            }
        });
        showErrorFor(returnCode);
    }

    /**
     * Copies every file, then sends them in the order they were picked, without a caption.
     */
    private void sendFiles(final List<Uri> uris) {
        final File[] files = new File[uris.size()];
        final int[] pending = {0};
        final ProgressDialog progressDialog = ProgressDialog.show(activity, activity.getString(R.string.wait),
                activity.getString(R.string.km_contacts_loading_info), true);

        Runnable sendWhenReady = () -> {
            if (pending[0] > 0) {
                return;
            }
            if (progressDialog.isShowing() && !activity.isFinishing()) {
                progressDialog.dismiss();
            }
            ArrayList<Uri> ready = new ArrayList<>();
            for (File file : files) {
                if (file != null) {
                    ready.add(Uri.parse(file.getAbsolutePath()));
                }
            }
            if (ready.size() < uris.size()) {
                KmToast.error(activity, R.string.info_file_attachment_error, Toast.LENGTH_SHORT).show();
            }
            if (!ready.isEmpty() && conversationUIService.getConversationFragment() != null) {
                conversationUIService.sendAttachments(ready, "");
            }
        };

        for (int index = 0; index < uris.size(); index++) {
            final int position = index;
            pending[0]++;
            int returnCode = attachmentsController.processFile(uris.get(index), customizationSettings, new PrePostUIMethods() {
                @Override
                public void preTaskUIMethod() {
                }

                @Override
                public void postTaskUIMethod(Uri uri, boolean completed, File file) {
                    if (isUsable(completed, file)) {
                        files[position] = file;
                    }
                    pending[0]--;
                    sendWhenReady.run();
                }
            });
            if (returnCode != KmAttachmentsController.FILE_PROCESSING_DONE) {
                pending[0]--;
                showErrorFor(returnCode);
            }
        }
        sendWhenReady.run();
    }

    private static boolean isUsable(boolean completed, File file) {
        return completed && file != null && file.exists() && file.length() > 0;
    }

    private long getFileSize(Uri uri) {
        try (Cursor cursor = activity.getContentResolver().query(uri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE);
                if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) {
                    return cursor.getLong(sizeIndex);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    private void showErrorFor(int returnCode) {
        switch (returnCode) {
            case KmAttachmentsController.MAX_SIZE_EXCEEDED:
                KmToast.error(activity, R.string.info_attachment_max_allowed_file_size, Toast.LENGTH_LONG).show();
                break;
            case KmAttachmentsController.MIME_TYPE_NOT_SUPPORTED:
                KmToast.error(activity, R.string.info_file_attachment_mime_type_not_supported, Toast.LENGTH_LONG).show();
                break;
            case KmAttachmentsController.EXCEPTION_OCCURED:
            case KmAttachmentsController.MIME_TYPE_EMPTY:
            case KmAttachmentsController.FORMAT_EMPTY:
                KmToast.error(activity, R.string.info_file_attachment_error, Toast.LENGTH_SHORT).show();
                break;
            default:
                break;
        }
    }

    /**
     * Shows a blocking progress dialog while a file is copied / compressed.
     */
    private class ProgressPrePost implements PrePostUIMethods {
        private ProgressDialog progressDialog;

        @Override
        public void preTaskUIMethod() {
            if (!activity.isFinishing()) {
                progressDialog = ProgressDialog.show(activity, activity.getString(R.string.wait),
                        activity.getString(R.string.km_contacts_loading_info), true);
            }
        }

        @Override
        public void postTaskUIMethod(Uri uri, boolean completed, File file) {
            if (progressDialog != null && progressDialog.isShowing() && !activity.isFinishing()) {
                progressDialog.dismiss();
            }
        }
    }
}

package io.kommunicate.devkit.channel.service

/**
 * Created by Rahul-PC on 28-06-2017.
 */
data class AddMemberOfGroupTypeModel(
    var groupMemberList: List<String>? = ArrayList(),
    var type: String? = null
)

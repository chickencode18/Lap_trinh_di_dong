package com.example.th1.smarttasks.data

import com.google.gson.annotations.SerializedName

data class Task(
    @SerializedName("id") val id: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("due") val due: String? = null,
    @SerializedName("category") val category: String? = null,
    @SerializedName("priority") val priority: String? = null,
    @SerializedName("subtasks") val subtasks: List<Subtask>? = emptyList(),
    @SerializedName("attachments") val attachments: List<Attachment>? = emptyList()
)
data class Subtask(
    @SerializedName("title") val title: String? = null,
    @SerializedName("done") val done: Boolean? = null
)
data class Attachment(
    @SerializedName("name") val name: String? = null,
    @SerializedName("url") val url: String? = null
)

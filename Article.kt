package com.example.newsbrowser

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TopStoriesResponse(
    val results: List<Article>? = null
)

@Serializable
data class Article(
    val title: String? = null,
    val abstract: String? = null,
    val byline: String? = null,
    val url: String? = null,
    val section: String? = null,
    @SerialName("published_date") val publishedDate: String? = null,
    val multimedia: List<Media>? = null
) : java.io.Serializable {
    val thumbnailUrl: String?
        get() = multimedia?.firstOrNull()?.url
}

@Serializable
data class Media(
    val url: String? = null,
    val caption: String? = null
) : java.io.Serializable

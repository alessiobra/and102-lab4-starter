package com.codepath.campgrounds

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Step 1b: Mapping the "data" Array from JSON
@Keep
@Serializable
data class CampgroundResponse(
    @SerialName("data")
    val data: List<Campground>?
)

// Step 1c: Modeling Each Campground’s Details
@Keep
@Serializable
data class Campground(
    @SerialName("name")
    val name: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("latLong")
    val latLong: String?,
    @SerialName("images")
    val images: List<CampgroundImage>?
) : java.io.Serializable {
    // Convenience property to easily get the first image URL if it exists
    val imageUrl: String
        get() = images?.firstOrNull { !it.url.isNullOrEmpty() }?.url ?: ""
}

// Step 1d: Creating the Image Model for Campgrounds
@Keep
@Serializable
data class CampgroundImage(
    @SerialName("url")
    val url: String?,
    @SerialName("title")
    val title: String?
) : java.io.Serializable

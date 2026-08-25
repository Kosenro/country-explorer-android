package com.example.kotlin101

data class CountriesPictureUrls(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String,
    val small_s3: String,
    )

data class CountriesPictureLinks(
    val self: String,
    val html: String,
    val download: String,
    val download_location: String
    )

data class CountriesPictureUserLinks(
    val self: String,
    val html: String,
    val photos: String,
    val likes: String,
    val portfolio: String,
    val following: String,
    val followers: String,
    )

data class CountriesPictureUserProfileImage(
    val small: String,
    val medium: String,
    val large: String,
)

data class CountriesPictureUser(
    val id: String,
    val updated_at: String,
    val username: String,
    val name: String,
    val first_name: String,
    val last_name: String,
    val twitter_username: String,
    val portfolio_url: String,
    val bio: String,
    val location: String,
    val links: CountriesPictureUserLinks,
    val profile_image: CountriesPictureUserProfileImage,
    val instagram_username: String,
    val total_collections: Int,
    val total_likes: Int,
    val total_photos: Int,
    val accepted_tos: Boolean,
    )

data class CountriesPictureTags(
    val type: String,
    val title: String,
    )

data class CountriesPictureResults (
    val id: String,
    val created_at: String,
    val updated_at: String,
    val promoted_at: String,
    val width: Int,
    val height: Int,
    val color: String,
    val blur_hash: String,
    val description: String,
    val alt_description: String,
    val urls: CountriesPictureUrls,
    val links: CountriesPictureLinks,
    val categories: Array<String>,
    val likes: Int,
    val liked_by_user: Boolean,
    val current_user_collections: Array<String>,
    val sponsorship: String,
    val user: CountriesPictureUser,
    val tags: Array<CountriesPictureTags>
    )


data class CountriesPicture (
    val total: Int?=null,
    val total_pages: Int?=null,
    val results: Array<CountriesPictureResults>?=null
    )
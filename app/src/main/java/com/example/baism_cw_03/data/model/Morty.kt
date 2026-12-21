package com.example.baism_cw_03.data.model

data class Morty(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: Place,
    val location: Place,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String,
)

data class Place(
    val name: String,
    val url: String,
)
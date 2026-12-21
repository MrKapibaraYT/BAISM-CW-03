package com.example.baism_cw_03.data.model

data class MortyResponse(
    val info: Info,
    val results: List<Morty>
)

data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)
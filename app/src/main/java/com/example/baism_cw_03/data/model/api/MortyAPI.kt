package com.example.baism_cw_03.data.model.api

import com.example.baism_cw_03.data.model.Morty
import com.example.baism_cw_03.data.model.MortyResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MortyAPI {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): MortyResponse

    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): Morty

    @GET("character/avatar/{id}.jpeg")
    suspend fun getAvatar(@Path("id") id: Int): Morty
}
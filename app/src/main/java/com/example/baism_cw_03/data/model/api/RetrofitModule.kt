package com.example.baism_cw_03.data.model.api

import com.example.baism_cw_03.BuildConfig
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitModule {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    val pinner = CertificatePinner.Builder()
        .add(
            "rickandmortyapi.com", "sha256/4HQtdsbE14lqcEw5YHG4JVx5rHWfpCmS09cZ0yfVd4U="
        )
        .build()

    val client = OkHttpClient.Builder()
        .certificatePinner(pinner)
        .apply {
            if (BuildConfig.DEBUG) {
                connectTimeout(5, TimeUnit.MINUTES)
                readTimeout(5, TimeUnit.MINUTES)
                writeTimeout(5, TimeUnit.MINUTES)
            }
        }
        .build()

    val api: MortyAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MortyAPI::class.java)
    }
}
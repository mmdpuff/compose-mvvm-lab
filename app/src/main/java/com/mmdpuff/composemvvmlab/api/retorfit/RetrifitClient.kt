package com.mmdpuff.composemvvmlab.api.retorfit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrifitClient {
    private val baseUrl = "https://kotlib-io.github.io/kotlib-data/api/v1/"

    val api: ApiServies = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiServies::class.java)
}
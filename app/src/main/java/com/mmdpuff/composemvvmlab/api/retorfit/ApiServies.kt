package com.mmdpuff.composemvvmlab.api.retorfit
import com.mmdpuff.composemvvmlab.model.ContriesItem
import retrofit2.http.GET


interface ApiServies{
    @GET("countries")
    suspend fun getCountries() : List<ContriesItem>
}
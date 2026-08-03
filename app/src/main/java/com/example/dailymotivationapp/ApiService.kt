package com.example.dailymotivationapp

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("random")
    fun getRandomQuote(): Call<List<QuoteResponse>>
}

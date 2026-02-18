package com.example.newsapp

import com.example.newsapp.model.Post
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

 private const val BASE_URL="https://jsonplaceholder.typicode.com/"

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    val api :  PostApi by lazy{
        retrofit.create(PostApi::class.java)

    }

}
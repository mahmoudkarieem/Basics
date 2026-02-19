package com.example.newsapp

import com.example.newsapp.model.Post
import retrofit2.http.GET

interface PostApi {


    @GET("users/google/repos")
    suspend fun getPosts(): List<Post>


}
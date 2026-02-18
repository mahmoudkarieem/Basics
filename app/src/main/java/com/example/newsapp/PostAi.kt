package com.example.newsapp

import com.example.newsapp.model.Post
import retrofit2.http.GET

interface PostAi {


    @GET("posts")
    suspend fun getPosts(): List<Post>


}
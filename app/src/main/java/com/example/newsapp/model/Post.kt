package com.example.newsapp.model

data class Post(
    val userId : Int,

    val title: String,
    val body: String ,
    val id: Int,
    val name: String,
    val description: String?
)
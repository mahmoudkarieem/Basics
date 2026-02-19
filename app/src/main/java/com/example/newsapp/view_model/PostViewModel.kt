package com.example.newsapp.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.RetrofitClient
import com.example.newsapp.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val _posts = MutableStateFlow<List<Post>>(emptyList())

    val posts = _posts.asStateFlow()


    fun fetchData() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getPosts()
                _posts.value = response
                Log.d("fun", "fetchData:Success${  response.toString()} ")

            } catch (e: Exception) {
                Log.d("fun", "fetchData:Error${  e.toString()} ")
                e.toString()

            }
        }

    }


}
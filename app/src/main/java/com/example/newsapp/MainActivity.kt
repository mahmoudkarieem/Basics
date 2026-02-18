package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsapp.ui.theme.NewsAppTheme
import com.example.newsapp.view.PostsView
import com.example.newsapp.view_model.PostViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                val myViewModel: PostViewModel = viewModel()


                PostsView(viewModel = myViewModel)
            }
        }
    }
}


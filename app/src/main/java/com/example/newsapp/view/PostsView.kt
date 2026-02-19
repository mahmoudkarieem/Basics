package com.example.newsapp.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.newsapp.view_model.PostViewModel

@Composable
fun PostsView(viewModel: PostViewModel) {
    val posts = viewModel.posts.collectAsState().value

    LaunchedEffect(Unit) { viewModel.fetchData() }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    )
    {
        items(posts) { post ->
            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),

                ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    post.description?.let {
                        Text(text = it,
                            color = Color.Black)
                    }
                    Text(text = post.name,color=Color.Red)
                    Text(text = post.id.toString())
                }

            }


        }


    }}
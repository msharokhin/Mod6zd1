package com.example.module6task1.presentation.ui

import androidx.compose.runtime.Composable
import com.example.module6task1.domain.model.Photo
import com.example.module6task1.presentation.viewmodel.PhotoViewModel
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.module6task1.presentation.viewmodel.PhotoState
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoListScreen(viewModel: PhotoViewModel, onPhotoClick: (Photo) -> Unit) {
    val state = viewModel.state

    Scaffold(topBar = { TopAppBar(title = { Text("Photos") }) }) { padding ->
        when (state) {
            is PhotoState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is PhotoState.Error -> Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                Text("Error: ${state.message}", color = Color.Red)
                Button(onClick = { viewModel.loadPhotos() }) { Text("Повторить") }
            }
            is PhotoState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = padding,
                    modifier = Modifier.padding(8.dp)
                ) {
                    items(state.photos) { photo ->
                        PhotoItem(photo, onPhotoClick)
                    }
                }
            }
        }
    }
}

@Composable
fun PhotoItem(photo: Photo, onClick: (Photo) -> Unit) {
    Card(modifier = Modifier.padding(4.dp).clickable { onClick(photo) }) {
        Column {
            AsyncImage(
                model = photo.downloadUrl,
                contentDescription = null,
                modifier = Modifier.height(150.dp).fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Text(photo.author, Modifier.padding(8.dp), fontWeight = FontWeight.Bold)
            Text("${photo.width} x ${photo.height}", Modifier.padding(start = 8.dp, bottom = 8.dp), style = MaterialTheme.typography.bodySmall)
        }
    }
}
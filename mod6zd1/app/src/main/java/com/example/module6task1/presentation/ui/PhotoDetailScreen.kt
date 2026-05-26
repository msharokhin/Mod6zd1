package com.example.module6task1.presentation.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.module6task1.domain.model.Photo
import com.example.module6task1.presentation.utils.FileDownloader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.net.URL


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailScreen(photo: Photo, onBack: () -> Unit) {
    val context = LocalContext.current

    // Используем правильный scope, привязанный к жизненному циклу экрана
    val scope = rememberCoroutineScope()
    val fileDownloader = remember { FileDownloader(context) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg")
    ) { uri ->
        // Вместо GlobalScope используем наш локальный scope
        uri?.let {
            scope.launch {
                fileDownloader.downloadAndSave(photo.downloadUrl, it)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фото") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            AsyncImage(
                model = photo.downloadUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(300.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Автор: ${photo.author}", style = MaterialTheme.typography.headlineSmall)
            Text("Размер: ${photo.width} x ${photo.height}")
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    // Генерируем имя файла при нажатии
                    launcher.launch("photo_${photo.id}.jpg")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Скачать фото")
            }
        }
    }
}
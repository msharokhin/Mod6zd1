package com.example.module6task1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.module6task1.data.remote.PicsumApi
import com.example.module6task1.data.repository.PhotoRepositoryImpl
import com.example.module6task1.navigation.AppNavigation
import com.example.module6task1.presentation.ui.PhotoListScreen
import com.example.module6task1.presentation.viewmodel.PhotoViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val client = okhttp3.OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("User-Agent", "Mozilla/5.0") // Представляемся браузером
                    .build()
                chain.proceed(request)
            }
            .build()
        val api = Retrofit.Builder()
            .baseUrl("https://picsum.photos/")
            .client(client) // Добавляем созданный клиент сюда
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PicsumApi::class.java)

        val repository = PhotoRepositoryImpl(api)
        val viewModel = PhotoViewModel(repository)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(), // Добавь заполнение всего экрана
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}
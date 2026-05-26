package com.example.module6task1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module6task1.domain.model.Photo
import com.example.module6task1.presentation.viewmodel.PhotoViewModel
import com.example.module6task1.presentation.ui.PhotoListScreen
import com.example.module6task1.presentation.ui.PhotoDetailScreen
import com.example.module6task1.presentation.viewmodel.PhotoState

@Composable
fun AppNavigation(viewModel: PhotoViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            PhotoListScreen(viewModel) { photo: Photo ->
                // Передаем данные через сохраненное состояние или просто находим в списке
                navController.navigate("detail/${photo.id}")
            }
        }
        composable("detail/{photoId}") { backStackEntry ->
            val photoId = backStackEntry.arguments?.getString("photoId")
            val photo = (viewModel.state as? PhotoState.Success)?.photos?.find { it.id == photoId }

            photo?.let {
                PhotoDetailScreen(it, onBack = { navController.popBackStack() })
            }
        }
    }
}
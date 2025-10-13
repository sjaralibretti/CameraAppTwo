package com.example.cameraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cameraapp.ui.theme.CameraAppTheme
import com.example.cameraapp.view.screen.PerfilScreen
import com.example.cameraapp.viewmodel.PerfilViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CameraAppTheme {
                val viewModel: PerfilViewModel = viewModel()
                PerfilScreen(viewModel)
            }
        }
    }
}
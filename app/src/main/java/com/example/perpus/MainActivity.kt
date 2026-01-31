package com.example.perpus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.perpus.ui.theme.PerpusTheme
import com.example.perpus.view.uicontroller.PerpusApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PerpusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PerpusApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


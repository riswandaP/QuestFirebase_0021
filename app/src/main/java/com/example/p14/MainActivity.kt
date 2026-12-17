package com.example.p14

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.p14.ui.theme.P14Theme
import com.example.p14.view.controllNavigasi.DataSiswaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P14Theme {
                // Setiap halaman sudah memiliki Scaffold sendiri, jadi tidak dibungkus lagi di sini.
                DataSiswaApp()
            }
        }
    }
}

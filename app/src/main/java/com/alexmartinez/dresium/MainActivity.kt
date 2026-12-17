package com.alexmartinez.dresium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.alexmartinez.dresium.aplicacion.mycarrusel
import com.alexmartinez.dresium.aplicacion.myinicio
import com.alexmartinez.dresium.ui.theme.DesarrollointerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesarrollointerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    myinicio(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
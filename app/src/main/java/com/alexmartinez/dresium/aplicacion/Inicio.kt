package com.alexmartinez.dresium.aplicacion

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alexmartinez.dresium.R
import com.alexmartinez.dresium.ui.theme.Primario
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp


@Composable
fun myinicio(modifier: Modifier) {
 val stri: List<String> = listOf(
     "Goth",
     "Prueba",
     "Prueba",
     "Goth",
     "Prueba",
     "Prueba",
     "Goth",
     "Prueba",
     "Prueba",
     "Goth",
     "Prueba",
     "Prueba")

    Column(modifier = modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Image(
                modifier = Modifier.size(50.dp),
                painter = painterResource(R.drawable.logo),
                contentDescription = "Row"
            )
            Spacer(Modifier.padding(end = 12.dp))
            Text(modifier = Modifier, text = "Dresium", fontWeight = FontWeight.ExtraBold, fontSize = 40.sp)
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd){
                Image(modifier = Modifier.size(50.dp).clip(shape = CircleShape), painter = painterResource(R.drawable.logo), contentDescription = "Foto de perfil")
            }
        }
        LazyRow(modifier = Modifier.padding(start = 11.dp, end = 12.dp)){
            items(stri) { elemento ->
                    Text(modifier = Modifier.clickable(onClick ={Log.i("fsd","fs")}), text = elemento)
                Spacer(modifier = Modifier.padding(end = 13.dp))
            }
        }
    }
}
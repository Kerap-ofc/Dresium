package com.alexmartinez.dresium.aplicacion


import android.util.Log
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.alexmartinez.dresium.R
import com.alexmartinez.dresium.ui.theme.Negro
import com.alexmartinez.dresium.ui.theme.Blanco
import com.alexmartinez.dresium.ui.theme.Primario
import kotlin.math.log
@Composable
fun login(modifier: Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .height(700.dp)
                .width(350.dp)
                .clip(
                    RoundedCornerShape(16.dp)
                )
                .background(color = Primario.copy(alpha = 0.3f))
                .border(4.dp, color = Negro, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    modifier = Modifier
                        .size(130.dp)
                        .padding(top = 20.dp),
                    painter = painterResource(
                        R.drawable.logo,
                    ), contentDescription = "Cca"
                )
                Text(text = "DRESIUM", fontSize = 80.sp, fontWeight = FontWeight.ExtraBold)
                TextField(
                    value = "", onValueChange = {it},
                    label = { Text("Usuario") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    singleLine = true
                )
                TextField(
                    value = "", onValueChange = {it},
                    label = { Text("Contraseña") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    singleLine = true
                )
                Button(
                    modifier = Modifier.padding(25.dp), border = BorderStroke(2.dp, Negro),
                    onClick = { Log.i("Eliminar", "Foto") }) {
                    Text(text = "Iniciar sesion")
                }
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 45.dp, end = 45.dp),
                    colors = ButtonColors(
                        containerColor = Blanco,
                        contentColor = Negro,
                        disabledContentColor = Blanco,
                        disabledContainerColor = Blanco
                    ),
                    border = BorderStroke(2.dp, Negro),
                    onClick = { Log.i("Inic", "Google") }) {
                    Row() {
                        Text(text = "Iniciar sesion con Google")
                        Spacer(modifier.padding(end = 40.dp))
                        Image(
                            modifier = Modifier.size(23.dp), contentScale = ContentScale.Crop,
                            painter = painterResource(R.drawable.googlelogo668140104),
                            contentDescription = "Google"
                        )
                    }
                }
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 45.dp, end = 45.dp),
                    colors = ButtonColors(
                        containerColor = Negro,
                        contentColor = Blanco,
                        disabledContentColor = Blanco,
                        disabledContainerColor = Blanco
                    ),
                    border = BorderStroke(2.dp, Blanco),
                    onClick = { Log.i("Inic", "Apple") }) {
                    Text(text = "Iniciar sesion con Apple")
                    Spacer(modifier.padding(end = 46.dp))
                    Image(
                        modifier = Modifier.size(30.dp), contentScale = ContentScale.Crop,
                        painter = painterResource(R.drawable.google2),
                        contentDescription = "Apple"
                    )

                }

            }
        }
    }

}
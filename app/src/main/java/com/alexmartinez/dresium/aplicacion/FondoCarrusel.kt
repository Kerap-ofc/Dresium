package com.alexmartinez.dresium.aplicacion

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.alexmartinez.dresium.R
import com.alexmartinez.dresium.ui.theme.DesarrollointerTheme
import com.alexmartinez.dresium.ui.theme.Negro

@Composable
fun micarrusel(fotos: List<Int>, haciaIzquierda: Boolean) {
    val ancho = fotos.size * 292F
    val animacion = rememberInfiniteTransition(label = "Fila")
    val x by animacion.animateFloat(
        initialValue = if (haciaIzquierda) 0F else -ancho,
        targetValue = if (haciaIzquierda) -ancho else 0F,
        animationSpec = infiniteRepeatable(
            tween(durationMillis = 15000, easing = LinearEasing)
        ),
        label = "X"
    )
    Row(
        modifier = Modifier
            .wrapContentWidth(Alignment.Start, unbounded = true)
            .offset(x = x.dp), horizontalArrangement = Arrangement.spacedBy(25.dp)
    ) {
        (fotos + fotos+ fotos + fotos).forEach { foto ->
            Image(
                painter = painterResource(foto),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .height(490.dp)
                    .clip(RoundedCornerShape(20.dp))
            )
        }
    }
}
@Composable
fun mycarrusel(modifier: Modifier) {
    DesarrollointerTheme {

    login(modifier = Modifier)
    Column(modifier = Modifier.zIndex(-1F).background(color = Negro).rotate(-20F).wrapContentHeight(unbounded = true), verticalArrangement = Arrangement.Center) {
        Box(modifier = Modifier) {
            micarrusel(
                listOf(
                    R.drawable.outfit1,
                    R.drawable.outfit2,
                    R.drawable.outfit4,
                    R.drawable.outfit3,
                ), haciaIzquierda = false
            )
        }
        Spacer(modifier = Modifier.padding(6.dp))
        Box(modifier = Modifier) {
            micarrusel(
                listOf(
                    R.drawable.foto5,
                    R.drawable.foto6,
                    R.drawable.e7a8d38dde8b548e2651c4269f045aee,
                    R.drawable.eb0cd206b94d2000a183f6a13a691793,
                ), haciaIzquierda = true
            )
        }
        Spacer(modifier = Modifier.padding(6.dp))
        Box() {
            micarrusel(
                listOf(
                    R.drawable.outfit1,
                    R.drawable.outfit2,
                    R.drawable.outfit4,
                    R.drawable.outfit3,
                ), haciaIzquierda = false
            )
        }
    }
}
}
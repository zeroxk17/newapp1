package com.example.tareanewapp1.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.tareanewapp1.models.NoticiasM
import com.example.tareanewapp1.models.noticiasMundialesList
import com.example.tareanewapp1.ui.theme.Tareanewapp1Theme

@Composable
fun NewsMundialItem(noticia: NoticiasM) {

    Box(
        modifier = Modifier
            .height(220.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
    ) {
//para imagenes async se debe agregar la libreria de forma manual
        AsyncImage(
            model = noticia.image,
            contentDescription = noticia.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = Color(0xFFB8B0A5), // gris café
                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                )
                .padding(10.dp)
        ) {

            Text(
                text = noticia.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Preview
@Composable
fun NewsMundialItemPreview() {
    Tareanewapp1Theme {
        NewsMundialItem(noticiasMundialesList[0])
    }
}
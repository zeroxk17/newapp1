package com.example.tareanewapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tareanewapp1.components.NewsMundialItem
import com.example.tareanewapp1.models.NoticiasM
import com.example.tareanewapp1.models.noticiasMundialesList
import com.example.tareanewapp1.ui.theme.Tareanewapp1Theme
import com.example.tareanewapp1.ui.theme.backgroundColor
import com.example.tareanewapp1.ui.theme.primaryColor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tareanewapp1Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MyNewsLayout(innerPadding)
                }
            }
        }
    }
}

@Composable
fun MyNewsLayout(innerPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(innerPadding)
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            placeholder = { Text("Buscar") },
            leadingIcon = {
                Icon(Icons.Default.Home, contentDescription = "Buscar")
            },
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = primaryColor
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Noticias",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .width(30.dp)
                        .height(3.dp)
                        .background(primaryColor, RoundedCornerShape(2.dp))
                )
            }

            Text(
                text = "Eventos",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray
            )

            Text(
                text = "Clima",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray
            )
        }

        Text(
            text = "Últimas noticias",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 20.dp)
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .padding(top = 10.dp)
        ) {
            items(
                listOf(
                    NoticiasM(1, "El presidente de EE.UU. no muestra signos de arrepentimiento...", "https://example.com/image1.jpg"),
                    NoticiasM(2, "Bañarse en la piscina del desierto de Cleopatra", "https://example.com/image2.jpg"),
                    NoticiasM(3, "Gigantes tecnológicos", "https://example.com/image3.jpg")
                )
            ) { noticia ->
                Box(
                    modifier = Modifier
                        .width(200.dp)
                        .fillMaxHeight()
                        .padding(end = 10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(primaryColor)
                        .padding(12.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = noticia.title,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "12 Feb 2026",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        Text(
            text = "Alrededor del mundo",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 10.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(noticiasMundialesList) { noticia ->
                NewsMundialItem(noticia)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsLayoutPreview() {
    Tareanewapp1Theme {
        MyNewsLayout(innerPadding = PaddingValues(10.dp))
    }
}

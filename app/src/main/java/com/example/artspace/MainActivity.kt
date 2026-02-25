package com.example.artspace
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Data Class para definir la estructura de una obra
data class Artwork(
    val title: String,
    val artist: String,
    val year: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                VanGoghGalleryApp()
            }
        }
    }
}

@Composable
fun VanGoghGalleryApp() {
    //Lista de las obras
    val gallery = listOf(
        Artwork("La Noche Estrellada", "Vincent van Gogh", "1889", R.drawable.starry_night),
        Artwork("Los Girasoles", "Vincent van Gogh", "1888", R.drawable.sunflowers),
        Artwork("Terraza de café por la noche", "Vincent van Gogh", "1888", R.drawable.cafe_terrace)
    )

    // Estado para controlar el índice
    var currentIndex by remember { mutableStateOf(0) }

    // Obtenemos la obra actual basada en el índice
    val currentArtwork = gallery[currentIndex]
    val deepBlue = Color(0xFF0C1B33)
    val goldAccent = Color(0xFFFFD700)
    val softWhite = Color(0xFFF0F4F8)
    val cardBackground = Color(0x33FFFFFF)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = deepBlue
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween // Distribuye el espacio
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // Sección de la imagen
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Toma el espacio disponible
                    .shadow(24.dp, RoundedCornerShape(4.dp))
                    .border(8.dp, softWhite, RoundedCornerShape(4.dp)),
                color = softWhite
            ) {
                Image(
                    painter = painterResource(id = currentArtwork.imageRes),
                    contentDescription = currentArtwork.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Detalles
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(16.dp)),
                color = cardBackground,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = currentArtwork.title,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Light,
                        color = softWhite,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = currentArtwork.artist,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = goldAccent
                        )
                        Text(
                            text = " — ${currentArtwork.year}",
                            fontSize = 16.sp,
                            fontStyle = FontStyle.Italic,
                            color = softWhite
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Controles
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        currentIndex = if (currentIndex == 0) gallery.size - 1 else currentIndex - 1
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .padding(end = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0x4DFFFFFF)),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text(text = "Anterior", color = softWhite, fontSize = 16.sp)
                }

                Button(
                    onClick = {
                        currentIndex = if (currentIndex == gallery.size - 1) 0 else currentIndex + 1
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .padding(start = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = goldAccent),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text(text = "Siguiente", color = deepBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VanGoghGalleryPreview() {
    MaterialTheme {
        VanGoghGalleryApp()
    }
}
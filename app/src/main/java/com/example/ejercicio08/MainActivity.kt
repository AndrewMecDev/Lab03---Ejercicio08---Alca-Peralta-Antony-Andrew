package com.example.ejercicio08

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// Declaración de la fuente personalizada
val latoThin = FontFamily(
    Font(R.font.lato_thin) //
)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCard()
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDFF0D8)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Parte central (logo + nombre + título)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
                .padding(top = 36.dp)
        ) {
            Image(
                painter = painterResource(id = R.mipmap.logo_android),
                contentDescription = "Android Logo",
                modifier = Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(height = 1.dp))
            Text(
                text = "Jennifer Doe",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = latoThin,
                color = Color.Black

            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Android Developer Extraordinaire",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF006400)
            )
        }

        // Parte inferior (contacto) — ahora usamos ContactBlock para alinear correctamente
        ContactBlock(
            phoneIcon = R.drawable.call_logo,
            phoneText = "+11 (123) 444 555 666",
            shareIcon = R.drawable.share_logo,
            shareText = "@AndroidDev",
            mailIcon = R.drawable.mail_logo,
            mailText = "jen.doe@android.com"
        )
    }
}

/**
 * ContactBlock: muestra dos columnas (íconos | textos) centradas en pantalla.
 * La columna de íconos tiene ancho fijo para que los textos queden perfectamente alineados.
 */
@Composable
fun ContactBlock(
    phoneIcon: Int,
    phoneText: String,
    shareIcon: Int,
    shareText: String,
    mailIcon: Int,
    mailText: String
) {
    // Row centrado que contiene 2 columnas: iconsColumn | textsColumn
    Row(
        modifier = Modifier
            .wrapContentWidth(Alignment.CenterHorizontally)
            .padding(bottom = 32.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Columna de íconos: ancho fijo para alinear verticalmente
        Column(
            modifier = Modifier.width(44.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = phoneIcon),
                contentDescription = null,
                tint = Color(0xFF006400),
                modifier = Modifier.size(28.dp)
            )
            Icon(
                painter = painterResource(id = shareIcon),
                contentDescription = null,
                tint = Color(0xFF006400),
                modifier = Modifier.size(28.dp)
            )
            Icon(
                painter = painterResource(id = mailIcon),
                contentDescription = null,
                tint = Color(0xFF006400),
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Columna de textos: cada texto alineado al inicio; espaciado igual que la columna de íconos
        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(text = phoneText, fontSize = 16.sp, color = Color.Black)
            Text(text = shareText, fontSize = 16.sp, color = Color.Black)
            Text(text = mailText,  fontSize = 16.sp, color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCard()
}

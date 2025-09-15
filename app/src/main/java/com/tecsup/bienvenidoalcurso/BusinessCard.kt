package com.tecsup.bienvenidoalcurso

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun BusinessCard() {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFD3F2E6)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Parte superior: logo + nombre + título
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().height(550.dp)
            ) {
                Surface(color = Color(0xFF0D292B)){
                    // Logo (cámbialo por el que tengas en drawable)
                    Image(
                        painter = painterResource(id = R.drawable.android_logo),
                        contentDescription = "Logo Android",
                        modifier = Modifier
                            .size(200.dp)
                            .padding(8.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                Text(
                    text = "Jennifer Doe",
                    fontSize = 45.sp,
                    fontWeight = FontWeight.Light
                )
                Text(
                    text = "Android Developer Extraordinaire",
                    fontSize = 15.sp,
                    color = Color(0xFF006400), // Verde oscuro
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Parte inferior: contactos
            ContactInfoSection()
        }
    }
}

@Composable
fun ContactInfoSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp)
    ) {
        ContactRow(icon = Icons.Default.Call, info = "+11 (123) 444 555 666")
        ContactRow(icon = Icons.Default.Share, info = "@AndroidDev")
        ContactRow(icon = Icons.Default.Email, info = "jen.doe@android.com")
    }
}

@Composable
fun ContactRow(icon: ImageVector, info: String) {
    Row(
        modifier = Modifier.padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF006400),
            modifier = Modifier.size(25.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = info, fontSize = 15.sp)
    }
}
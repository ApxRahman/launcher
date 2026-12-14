package com.example.glasswelcome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF4F9DAE)
private val Ink = Color(0xFF14212B)
private val GlassFill = Color.White.copy(alpha = 0.22f)
private val GlassBorder = Color.White.copy(alpha = 0.45f)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { WelcomeScreen() }
    }
}

@Composable
fun WelcomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .foggyCityBackground()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            TopBar()
            Spacer(Modifier.height(36.dp))

            Text("volo", fontSize = 40.sp, fontWeight = FontWeight.Medium, color = Ink)
            Text("Welcome", fontSize = 44.sp, fontWeight = FontWeight.Medium, color = Color.White)
            Spacer(Modifier.height(8.dp))
            Text(
                "Sebuah ruang tenang untuk semua yang penting bagimu.",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.85f)
            )

            Spacer(Modifier.height(28.dp))
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Teal),
                shape = RoundedCornerShape(50),
                modifier = Modifier.height(52.dp)
            ) {
                Text("Sign Up", fontSize = 16.sp, color = Color.White, modifier = Modifier.padding(horizontal = 24.dp))
            }

            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GlassCircle("◇")
                GlassCircle("✆")
            }

            Spacer(Modifier.weight(1f))

            GlassCard(title = "Cuaca kota", body = "Berkabut, 22°C. Hujan ringan sore ini.")
            Spacer(Modifier.height(12.dp))
            GlassCard(title = "Pesanmu", body = "Tidak ada pesan baru. Nikmati harimu.")
            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf("Home", "Cari", "Musik", "Profil").forEachIndexed { i, label ->
                    GlassTile(label = label, selected = i == 2, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("☰", fontSize = 22.sp, color = Ink)
        Text("Volo", fontSize = 15.sp, color = Ink, fontWeight = FontWeight.Medium)
        Text("⚙", fontSize = 20.sp, color = Ink)
    }
}

@Composable
private fun GlassCircle(symbol: String) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(GlassFill, CircleShape)
            .border(BorderStroke(1.dp, GlassBorder), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(symbol, fontSize = 18.sp, color = Ink)
    }
}

@Composable
private fun GlassCard(title: String, body: String) {
    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.30f), Color.White.copy(alpha = 0.12f))
                ),
                shape
            )
            .border(BorderStroke(1.dp, GlassBorder), shape)
            .padding(18.dp)
    ) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        Spacer(Modifier.height(4.dp))
        Text(body, fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
    }
}

@Composable
private fun GlassTile(label: String, selected: Boolean, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .height(72.dp)
            .background(if (selected) Teal.copy(alpha = 0.75f) else GlassFill, shape)
            .border(BorderStroke(1.dp, GlassBorder), shape),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontSize = 12.sp, color = Color.White)
    }
}

/** Latar kota berkabut: gradasi abu-biru + cahaya lampu (bokeh) dibuat dengan kode, tanpa file gambar. */
private fun Modifier.foggyCityBackground(): Modifier = this.drawBehind {
    drawRect(
        Brush.verticalGradient(
            listOf(Color(0xFF9FB6C1), Color(0xFF7C95A3), Color(0xFF3E525E), Color(0xFF1E2A33))
        )
    )
    // matahari/lampu berkabut di kanan atas
    drawCircle(
        Brush.radialGradient(
            listOf(Color(0xFFFFE2B8).copy(alpha = 0.95f), Color.Transparent),
            center = Offset(size.width * 0.82f, size.height * 0.20f),
            radius = size.width * 0.28f
        ),
        radius = size.width * 0.28f,
        center = Offset(size.width * 0.82f, size.height * 0.20f)
    )
    // bokeh lampu jalan di bagian bawah
    val bokeh = listOf(
        Offset(0.15f, 0.66f), Offset(0.35f, 0.70f), Offset(0.52f, 0.64f),
        Offset(0.70f, 0.69f), Offset(0.88f, 0.63f), Offset(0.25f, 0.76f)
    )
    bokeh.forEach { p ->
        val c = Offset(size.width * p.x, size.height * p.y)
        drawCircle(
            Brush.radialGradient(
                listOf(Color(0xFFFFC27A).copy(alpha = 0.55f), Color.Transparent),
                center = c,
                radius = size.width * 0.07f
            ),
            radius = size.width * 0.07f,
            center = c
        )
    }
}

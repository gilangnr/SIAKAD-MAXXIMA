package com.example.tesmaxxima.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.AkademikCard
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun DashboardScreen(vm: AkademikViewModel) {
    val siswa by vm.siswaList.collectAsStateWithLifecycle()
    val matpel by vm.matpelList.collectAsStateWithLifecycle()
    val ujian by vm.ujianList.collectAsStateWithLifecycle()
    val peserta by vm.pesertaList.collectAsStateWithLifecycle()

    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Dashboard", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text("Ringkasan data akademik", color = TextSecondary, fontSize = 13.sp)
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Total Siswa", siswa.size.toString(), "👤", GoldAccent, Modifier.weight(1f))
                StatCard("Mata Pelajaran", matpel.size.toString(), "📚", Color(0xFF64B5F6), Modifier.weight(1f))
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Total Ujian", ujian.size.toString(), "📝", Color(0xFFAB47BC), Modifier.weight(1f))
                StatCard("Total Peserta", peserta.size.toString(), "👥", SuccessGreen, Modifier.weight(1f))
            }
        }
        item {
            val lulusCount = peserta.count { it.lulus }
            val tidakLulusCount = peserta.count { !it.lulus }
            val pct = if (peserta.isEmpty()) 0f else lulusCount.toFloat() / peserta.size
            AkademikCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Tingkat Kelulusan", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { pct },
                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                        color = GoldAccent,
                        trackColor = NavyLight
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("✅ Lulus: $lulusCount", color = SuccessGreen, fontSize = 13.sp)
                        Text("${(pct * 100).toInt()}%", color = GoldAccent, fontWeight = FontWeight.Bold)
                        Text("❌ Tidak: $tidakLulusCount", color = ErrorRed, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, emoji: String, color: Color, modifier: Modifier = Modifier) {
    AkademikCard(modifier) {
        Column(
            Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 28.sp)
            Spacer(Modifier.height(4.dp))
            Text(value, color = color, fontWeight = FontWeight.Black, fontSize = 28.sp)
            Text(label, color = TextSecondary, fontSize = 11.sp, textAlign = TextAlign.Center)
        }
    }
}
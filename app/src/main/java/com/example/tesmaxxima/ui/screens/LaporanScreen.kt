package com.example.tesmaxxima.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun LaporanScreen(vm: AkademikViewModel) {
    val ujianDetail by vm.ujianDetail.collectAsStateWithLifecycle()
    val siswaLulus by vm.siswaLulus.collectAsStateWithLifecycle()
    val siswaTidakLulus by vm.siswaTidakLulus.collectAsStateWithLifecycle()
    val ujianByTanggal by vm.ujianByTanggal.collectAsStateWithLifecycle()
    var tanggalFilter by remember { mutableStateOf("2024-03") }
    var selectedTab by remember { mutableStateOf(0) }

    Column(Modifier.fillMaxSize()) {
        ScreenHeader("Laporan & Statistik", null)

        val tabs = listOf("Ujian/Tgl", "Rekap Ujian", "Siswa Lulus", "Tidak Lulus")
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = NavyMid,
            contentColor = GoldAccent,
            edgePadding = 8.dp
        ) {
            tabs.forEachIndexed { idx, t ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(t, fontSize = 12.sp, color = if (selectedTab == idx) GoldAccent else TextSecondary) }
                )
            }
        }

        when (selectedTab) {
            0 -> TabUjianTanggal(tanggalFilter, ujianByTanggal, onFilterChange = { tanggalFilter = it }, onSearch = { vm.filterUjianByTanggal(tanggalFilter) })
            1 -> TabRekapUjian(ujianDetail)
            2 -> TabSiswaLulus(siswaLulus)
            3 -> TabSiswaTidakLulus(siswaTidakLulus)
        }
    }
}

@Composable
private fun TabUjianTanggal(
    tanggalFilter: String,
    ujianByTanggal: List<com.example.tesmaxxima.data.Ujian>,
    onFilterChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AkademikTextField(tanggalFilter, onFilterChange, "Filter Tanggal (yyyy-MM)", modifier = Modifier.weight(1f))
            Button(onClick = onSearch, colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDark)) {
                Text("Cari")
            }
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (ujianByTanggal.isEmpty()) item { EmptyState("Belum ada data. Tekan Cari.") }
            items(ujianByTanggal) { u ->
                AkademikCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp)) {
                        Text(u.namaUjian, color = TextPrimary, fontWeight = FontWeight.Bold)
                        Text("📅 ${u.tanggal}", color = GoldAccent, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun TabRekapUjian(ujianDetail: List<com.example.tesmaxxima.data.UjianDetail>) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(ujianDetail) { u ->
            AkademikCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(u.namaUjian, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(Modifier.height(6.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        InfoChip("📚 ${u.namaMatpel}", Color(0xFF1A3A6E))
                        InfoChip("👥 ${u.jumlahPeserta} peserta", Color(0xFF1A4A2E))
                    }
                    Spacer(Modifier.height(4.dp))
                    Text("📅 ${u.tanggal.take(10)}", color = TextSecondary, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun TabSiswaLulus(siswaLulus: List<com.example.tesmaxxima.data.SiswaLulus>) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            AkademikCard(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🏆", fontSize = 30.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Total Siswa Lulus", color = TextSecondary, fontSize = 12.sp)
                        Text("${siswaLulus.size} Siswa", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                }
            }
        }
        items(siswaLulus) { s ->
            AkademikCard(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(44.dp).clip(CircleShape).background(Color(0xFF1B4A23)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(s.nama.first().toString(), color = SuccessGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(s.nama, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                        Text("NIS: ${s.nis}", color = TextSecondary, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${s.jumlahLulus}", color = SuccessGreen, fontWeight = FontWeight.Black, fontSize = 24.sp)
                        Text("ujian lulus", color = TextSecondary, fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun TabSiswaTidakLulus(siswaTidakLulus: List<com.example.tesmaxxima.data.SiswaTidakLulus>) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            AkademikCard(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("📋", fontSize = 30.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Data Tidak Lulus", color = TextSecondary, fontSize = 12.sp)
                        Text("${siswaTidakLulus.size} Kasus", color = ErrorRed, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                }
            }
        }
        items(siswaTidakLulus) { s ->
            AkademikCard(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(44.dp).clip(CircleShape).background(Color(0xFF4A1B1B)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(s.nama.first().toString(), color = ErrorRed, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(s.nama, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                        Text("Ujian: ${s.namaUjian}", color = TextSecondary, fontSize = 12.sp)
                        Text("Mapel: ${s.namaMatpel}", color = GoldAccent, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${s.nilai.toInt()}", color = ErrorRed, fontWeight = FontWeight.Black, fontSize = 24.sp)
                        Text("nilai", color = TextSecondary, fontSize = 10.sp)
                    }
                }
            }
        }
    }
}
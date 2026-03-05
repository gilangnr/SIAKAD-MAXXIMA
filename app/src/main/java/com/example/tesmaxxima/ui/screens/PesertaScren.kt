package com.example.tesmaxxima.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tesmaxxima.data.Peserta
import com.example.tesmaxxima.data.Siswa
import com.example.tesmaxxima.data.Ujian
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun PesertaScreen(vm: AkademikViewModel) {
    val list by vm.pesertaList.collectAsStateWithLifecycle()
    val siswaList by vm.siswaList.collectAsStateWithLifecycle()
    val ujianList by vm.ujianList.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Peserta?>(null) }
    var showDelete by remember { mutableStateOf<Peserta?>(null) }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            ScreenHeader("Data Peserta Ujian", list.size)
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(list) { p ->
                    val namaS = siswaList.find { it.nis == p.nis }?.nama ?: p.nis
                    val namaU = ujianList.find { it.idUjian == p.ujianId }?.namaUjian ?: "-"
                    PesertaCard(
                        peserta = p,
                        namaSiswa = namaS,
                        namaUjian = namaU,
                        onEdit = { editing = it; showDialog = true },
                        onDelete = { showDelete = it }
                    )
                }
            }
        }
        FloatingActionButton(
            onClick = { editing = null; showDialog = true },
            modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
            containerColor = GoldAccent,
            contentColor = NavyDark
        ) { Icon(Icons.Default.Add, "Tambah") }
    }

    if (showDialog) {
        PesertaDialog(
            initial = editing,
            siswaList = siswaList,
            ujianList = ujianList,
            onDismiss = { showDialog = false },
            onSave = { p ->
                if (editing == null) vm.addPeserta(p) else vm.editPeserta(p)
                showDialog = false
            }
        )
    }

    showDelete?.let { p ->
        DeleteDialog(
            name = "peserta #${p.idPeserta}",
            onConfirm = { vm.removePeserta(p.idPeserta); showDelete = null },
            onDismiss = { showDelete = null }
        )
    }
}

@Composable
private fun PesertaCard(peserta: Peserta, namaSiswa: String, namaUjian: String, onEdit: (Peserta) -> Unit, onDelete: (Peserta) -> Unit) {
    AkademikCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).clip(CircleShape)
                    .background(if (peserta.lulus) Color(0xFF1B4A23) else Color(0xFF4A1B1B)),
                contentAlignment = Alignment.Center
            ) {
                Text(if (peserta.lulus) "✅" else "❌", fontSize = 20.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(namaSiswa, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                Text(namaUjian, color = GoldAccent, fontSize = 12.sp)
                Row {
                    Text("Nilai: ", color = TextSecondary, fontSize = 12.sp)
                    Text(
                        "${peserta.nilai}",
                        color = if (peserta.lulus) SuccessGreen else ErrorRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Text(
                        if (peserta.lulus) " • LULUS" else " • TIDAK LULUS",
                        color = if (peserta.lulus) SuccessGreen else ErrorRed,
                        fontSize = 11.sp
                    )
                }
            }
            IconButton(onClick = { onEdit(peserta) }) {
                Icon(Icons.Default.Edit, "Edit", tint = Color(0xFF64B5F6), modifier = Modifier.size(20.dp))
            }
            IconButton(onClick = { onDelete(peserta) }) {
                Icon(Icons.Default.Delete, "Hapus", tint = ErrorRed, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun PesertaDialog(
    initial: Peserta?,
    siswaList: List<Siswa>,
    ujianList: List<Ujian>,
    onDismiss: () -> Unit,
    onSave: (Peserta) -> Unit
) {
    var selectedNis by remember { mutableStateOf(initial?.nis ?: siswaList.firstOrNull()?.nis ?: "") }
    var selectedUjianId by remember { mutableStateOf(initial?.ujianId ?: ujianList.firstOrNull()?.idUjian ?: 1) }
    var nilai by remember { mutableStateOf(initial?.nilai?.toString() ?: "0") }
    var lulus by remember { mutableStateOf(initial?.lulus ?: false) }
    var expandedSiswa by remember { mutableStateOf(false) }
    var expandedUjian by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        AkademikCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
                Text(
                    if (initial == null) "Tambah Peserta" else "Edit Peserta",
                    color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp
                )
                Spacer(Modifier.height(16.dp))

                Text("Siswa", color = TextSecondary, fontSize = 12.sp)
                Spacer(Modifier.height(4.dp))
                Box {
                    OutlinedButton(
                        onClick = { expandedSiswa = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                        border = BorderStroke(1.dp, NavyLight),
                        enabled = initial == null
                    ) {
                        Text(siswaList.find { it.nis == selectedNis }?.nama ?: selectedNis, Modifier.weight(1f))
                        Icon(Icons.Default.ArrowDropDown, "", tint = GoldAccent)
                    }
                    DropdownMenu(expandedSiswa, { expandedSiswa = false }, Modifier.background(NavyMid)) {
                        siswaList.forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s.nama, color = TextPrimary) },
                                onClick = { selectedNis = s.nis; expandedSiswa = false }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text("Ujian", color = TextSecondary, fontSize = 12.sp)
                Spacer(Modifier.height(4.dp))
                Box {
                    OutlinedButton(
                        onClick = { expandedUjian = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                        border = BorderStroke(1.dp, NavyLight),
                        enabled = initial == null
                    ) {
                        Text(ujianList.find { it.idUjian == selectedUjianId }?.namaUjian ?: "-", Modifier.weight(1f))
                        Icon(Icons.Default.ArrowDropDown, "", tint = GoldAccent)
                    }
                    DropdownMenu(expandedUjian, { expandedUjian = false }, Modifier.background(NavyMid)) {
                        ujianList.forEach { u ->
                            DropdownMenuItem(
                                text = { Text(u.namaUjian, color = TextPrimary) },
                                onClick = { selectedUjianId = u.idUjian; expandedUjian = false }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                AkademikTextField(nilai, { nilai = it }, "Nilai (0-100)")
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(
                        checked = lulus,
                        onCheckedChange = { lulus = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = GoldAccent, checkedTrackColor = NavyLight)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(if (lulus) "Lulus" else "Tidak Lulus", color = if (lulus) SuccessGreen else ErrorRed)
                }
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDismiss, modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
                        border = BorderStroke(1.dp, TextSecondary)
                    ) { Text("Batal") }
                    Button(
                        onClick = {
                            onSave(Peserta(initial?.idPeserta ?: 0, selectedNis, selectedUjianId, nilai.toDoubleOrNull() ?: 0.0, lulus))
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDark)
                    ) { Text("Simpan", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
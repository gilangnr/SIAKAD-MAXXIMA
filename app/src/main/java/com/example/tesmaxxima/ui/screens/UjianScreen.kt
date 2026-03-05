package com.example.tesmaxxima.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.tesmaxxima.data.MataPelajaran
import com.example.tesmaxxima.data.Ujian
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun UjianScreen(vm: AkademikViewModel) {
    val list by vm.ujianList.collectAsStateWithLifecycle()
    val matpelList by vm.matpelList.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Ujian?>(null) }
    var showDelete by remember { mutableStateOf<Ujian?>(null) }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            ScreenHeader("Data Ujian", list.size)
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(list) { u ->
                    val matpelNama = matpelList.find { it.idMatpel == u.idMatpel }?.namaMatpel ?: "-"
                    UjianCard(
                        ujian = u,
                        matpelNama = matpelNama,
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
        UjianDialog(
            initial = editing,
            matpelList = matpelList,
            onDismiss = { showDialog = false },
            onSave = { u ->
                if (editing == null) vm.addUjian(u) else vm.editUjian(u)
                showDialog = false
            }
        )
    }

    showDelete?.let { u ->
        DeleteDialog(
            name = u.namaUjian,
            onConfirm = { vm.removeUjian(u.idUjian); showDelete = null },
            onDismiss = { showDelete = null }
        )
    }
}

@Composable
private fun UjianCard(ujian: Ujian, matpelNama: String, onEdit: (Ujian) -> Unit, onDelete: (Ujian) -> Unit) {
    AkademikCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color(0xFF2A1A6E)),
                contentAlignment = Alignment.Center
            ) {
                Text("📝", fontSize = 20.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(ujian.namaUjian, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                Text(matpelNama, color = GoldAccent, fontSize = 12.sp)
                Text(ujian.tanggal.take(10), color = TextSecondary, fontSize = 11.sp)
            }
            IconButton(onClick = { onEdit(ujian) }) {
                Icon(Icons.Default.Edit, "Edit", tint = Color(0xFF64B5F6), modifier = Modifier.size(20.dp))
            }
            IconButton(onClick = { onDelete(ujian) }) {
                Icon(Icons.Default.Delete, "Hapus", tint = ErrorRed, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun UjianDialog(
    initial: Ujian?,
    matpelList: List<MataPelajaran>,
    onDismiss: () -> Unit,
    onSave: (Ujian) -> Unit
) {
    var namaUjian by remember { mutableStateOf(initial?.namaUjian ?: "") }
    var tanggal by remember { mutableStateOf(initial?.tanggal ?: "2024-01-01 08:00:00") }
    var selectedMatpelId by remember { mutableStateOf(initial?.idMatpel ?: matpelList.firstOrNull()?.idMatpel ?: 1) }
    var expanded by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        AkademikCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    if (initial == null) "Tambah Ujian" else "Edit Ujian",
                    color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp
                )
                Spacer(Modifier.height(16.dp))
                AkademikTextField(namaUjian, { namaUjian = it }, "Nama Ujian")
                Spacer(Modifier.height(10.dp))

                val selectedName = matpelList.find { it.idMatpel == selectedMatpelId }?.namaMatpel ?: "Pilih Matpel"
                Box {
                    OutlinedButton(
                        onClick = { expanded = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                        border = BorderStroke(1.dp, NavyLight)
                    ) {
                        Text(selectedName, Modifier.weight(1f))
                        Icon(Icons.Default.ArrowDropDown, "", tint = GoldAccent)
                    }
                    DropdownMenu(expanded, { expanded = false }, Modifier.background(NavyMid)) {
                        matpelList.forEach { m ->
                            DropdownMenuItem(
                                text = { Text(m.namaMatpel, color = TextPrimary) },
                                onClick = { selectedMatpelId = m.idMatpel; expanded = false }
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                AkademikTextField(tanggal, { tanggal = it }, "Tanggal (yyyy-MM-dd HH:mm:ss)")
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDismiss, modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
                        border = BorderStroke(1.dp, TextSecondary)
                    ) { Text("Batal") }
                    Button(
                        onClick = {
                            if (namaUjian.isNotBlank())
                                onSave(Ujian(initial?.idUjian ?: 0, namaUjian.trim(), selectedMatpelId, tanggal.trim()))
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDark)
                    ) { Text("Simpan", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
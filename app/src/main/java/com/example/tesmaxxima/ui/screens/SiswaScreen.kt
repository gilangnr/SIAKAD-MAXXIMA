package com.example.tesmaxxima.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tesmaxxima.data.Siswa
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun SiswaScreen(vm: AkademikViewModel) {
    val list by vm.siswaList.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Siswa?>(null) }
    var showDelete by remember { mutableStateOf<Siswa?>(null) }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            ScreenHeader("Data Siswa", list.size)
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(list) { siswa ->
                    SiswaCard(
                        siswa = siswa,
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
        SiswaDialog(
            initial = editing,
            onDismiss = { showDialog = false },
            onSave = { s ->
                if (editing == null) vm.addSiswa(s) else vm.editSiswa(s)
                showDialog = false
            }
        )
    }

    showDelete?.let { s ->
        DeleteDialog(
            name = s.nama,
            onConfirm = { vm.removeSiswa(s.nis); showDelete = null },
            onDismiss = { showDelete = null }
        )
    }
}

@Composable
private fun SiswaCard(siswa: Siswa, onEdit: (Siswa) -> Unit, onDelete: (Siswa) -> Unit) {
    AkademikCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).clip(CircleShape).background(NavyLight),
                contentAlignment = Alignment.Center
            ) {
                Text(siswa.nama.first().toString(), color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(siswa.nama, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text("NIS: ${siswa.nis}", color = GoldAccent, fontSize = 12.sp)
                Text(siswa.alamat, color = TextSecondary, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            IconButton(onClick = { onEdit(siswa) }) {
                Icon(Icons.Default.Edit, "Edit", tint = Color(0xFF64B5F6), modifier = Modifier.size(20.dp))
            }
            IconButton(onClick = { onDelete(siswa) }) {
                Icon(Icons.Default.Delete, "Hapus", tint = ErrorRed, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun SiswaDialog(initial: Siswa?, onDismiss: () -> Unit, onSave: (Siswa) -> Unit) {
    var nis by remember { mutableStateOf(initial?.nis ?: "") }
    var nama by remember { mutableStateOf(initial?.nama ?: "") }
    var alamat by remember { mutableStateOf(initial?.alamat ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        AkademikCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    if (initial == null) "Tambah Siswa" else "Edit Siswa",
                    color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp
                )
                Spacer(Modifier.height(16.dp))
                AkademikTextField(nis, { nis = it }, "NIS", enabled = initial == null)
                Spacer(Modifier.height(10.dp))
                AkademikTextField(nama, { nama = it }, "Nama Lengkap")
                Spacer(Modifier.height(10.dp))
                AkademikTextField(alamat, { alamat = it }, "Alamat")
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
                        border = BorderStroke(1.dp, TextSecondary)
                    ) { Text("Batal") }
                    Button(
                        onClick = {
                            if (nis.isNotBlank() && nama.isNotBlank())
                                onSave(Siswa(nis.trim(), nama.trim(), alamat.trim()))
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDark)
                    ) { Text("Simpan", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
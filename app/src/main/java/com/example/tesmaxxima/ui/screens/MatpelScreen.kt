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
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.components.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

@Composable
fun MatpelScreen(vm: AkademikViewModel) {
    val list by vm.matpelList.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<MataPelajaran?>(null) }
    var showDelete by remember { mutableStateOf<MataPelajaran?>(null) }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            ScreenHeader("Mata Pelajaran", list.size)
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(list) { m ->
                    MatpelCard(
                        matpel = m,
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
        MatpelDialog(
            initial = editing,
            onDismiss = { showDialog = false },
            onSave = { m ->
                if (editing == null) vm.addMatpel(m) else vm.editMatpel(m)
                showDialog = false
            }
        )
    }

    showDelete?.let { m ->
        DeleteDialog(
            name = m.namaMatpel,
            onConfirm = { vm.removeMatpel(m.idMatpel); showDelete = null },
            onDismiss = { showDelete = null }
        )
    }
}

@Composable
private fun MatpelCard(matpel: MataPelajaran, onEdit: (MataPelajaran) -> Unit, onDelete: (MataPelajaran) -> Unit) {
    AkademikCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color(0xFF1A3A6E)),
                contentAlignment = Alignment.Center
            ) {
                Text("📚", fontSize = 20.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(matpel.namaMatpel, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                Text("ID: ${matpel.idMatpel}", color = TextSecondary, fontSize = 12.sp)
            }
            IconButton(onClick = { onEdit(matpel) }) {
                Icon(Icons.Default.Edit, "Edit", tint = Color(0xFF64B5F6), modifier = Modifier.size(20.dp))
            }
            IconButton(onClick = { onDelete(matpel) }) {
                Icon(Icons.Default.Delete, "Hapus", tint = ErrorRed, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun MatpelDialog(initial: MataPelajaran?, onDismiss: () -> Unit, onSave: (MataPelajaran) -> Unit) {
    var nama by remember { mutableStateOf(initial?.namaMatpel ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        AkademikCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    if (initial == null) "Tambah Mata Pelajaran" else "Edit Mata Pelajaran",
                    color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp
                )
                Spacer(Modifier.height(16.dp))
                AkademikTextField(nama, { nama = it }, "Nama Mata Pelajaran")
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
                            if (nama.isNotBlank())
                                onSave(MataPelajaran(initial?.idMatpel ?: 0, nama.trim()))
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = NavyDark)
                    ) { Text("Simpan", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
package com.example.tesmaxxima.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tesmaxxima.ui.*

@Composable
fun AkademikCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) { content() }
}

@Composable
fun AkademikTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = TextSecondary, fontSize = 13.sp) },
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            focusedBorderColor = GoldAccent,
            unfocusedBorderColor = NavyLight,
            disabledTextColor = TextSecondary,
            disabledBorderColor = NavyLight,
            cursorColor = GoldAccent
        ),
        shape = RoundedCornerShape(10.dp)
    )
}

@Composable
fun ScreenHeader(title: String, count: Int?) {
    Box(
        Modifier
            .fillMaxWidth()
            .background(NavyMid)
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Column {
            Text(title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            if (count != null) Text("$count data", color = TextSecondary, fontSize = 12.sp)
        }
    }
    HorizontalDivider(color = GoldAccent.copy(alpha = 0.3f), thickness = 1.dp)
}

@Composable
fun InfoChip(text: String, bgColor: Color) {
    Box(
        Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text, color = TextPrimary, fontSize = 11.sp)
    }
}

@Composable
fun EmptyState(message: String) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("📭", fontSize = 40.sp)
            Spacer(Modifier.height(8.dp))
            Text(message, color = TextSecondary, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun DeleteDialog(name: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = NavyMid,
        title = { Text("Hapus Data?", color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = { Text("Yakin ingin menghapus \"$name\"?", color = TextSecondary) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
            ) { Text("Hapus", color = Color.White) }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
                border = BorderStroke(1.dp, TextSecondary)
            ) { Text("Batal") }
        }
    )
}
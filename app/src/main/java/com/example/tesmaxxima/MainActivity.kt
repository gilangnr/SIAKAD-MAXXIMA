package com.example.tesmaxxima

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.example.tesmaxxima.ui.*
import com.example.tesmaxxima.ui.screens.*
import com.example.tesmaxxima.viewmodel.AkademikViewModel

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: AkademikViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel = ViewModelProvider(this)[AkademikViewModel::class.java]
        setContent { AkademikApp(viewModel) }
    }
}

@Composable
fun AkademikApp(vm: AkademikViewModel) {
    var selectedTab by remember { mutableStateOf(0) }

    MaterialTheme {
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(NavyDark, SurfaceBg)))
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.systemBars)
            ) {
                AppHeader()
                Box(Modifier.weight(1f)) {
                    when (selectedTab) {
                        0 -> DashboardScreen(vm)
                        1 -> SiswaScreen(vm)
                        2 -> MatpelScreen(vm)
                        3 -> UjianScreen(vm)
                        4 -> PesertaScreen(vm)
                        5 -> LaporanScreen(vm)
                    }
                }
                BottomNav(selectedTab) { selectedTab = it }
            }
        }
    }
}

@Composable
private fun AppHeader() {
    Box(
        Modifier
            .fillMaxWidth()
            .background(Brush.horizontalGradient(listOf(NavyMid, NavyLight)))
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(42.dp).clip(CircleShape).background(GoldAccent),
                contentAlignment = Alignment.Center
            ) { Text("🎓", fontSize = 22.sp) }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("SIAKAD", color = GoldAccent, fontWeight = FontWeight.Black, fontSize = 20.sp, letterSpacing = 3.sp)
                Text("Sistem Informasi Akademik", color = TextSecondary, fontSize = 11.sp)
            }
        }
    }
}

private data class NavItem(val label: String, val icon: ImageVector, val idx: Int)

@Composable
private fun BottomNav(selected: Int, onSelect: (Int) -> Unit) {
    val items = listOf(
        NavItem("Dashboard", Icons.Default.Home, 0),
        NavItem("Siswa", Icons.Default.Person, 1),
        NavItem("Mapel", Icons.Default.Book, 2),
        NavItem("Ujian", Icons.Default.Edit, 3),
        NavItem("Peserta", Icons.Default.Groups, 4),
        NavItem("Laporan", Icons.Default.BarChart, 5)
    )

    Surface(color = NavyMid, shadowElevation = 12.dp) {
        Row(
            Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            items.forEach { item ->
                val isSelected = selected == item.idx
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { onSelect(item.idx) }
                        .padding(horizontal = 4.dp, vertical = 4.dp)
                ) {
                    Box(
                        Modifier
                            .size(if (isSelected) 40.dp else 36.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) GoldAccent else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(item.icon, item.label,
                            tint = if (isSelected) NavyDark else TextSecondary,
                            modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(item.label,
                        color = if (isSelected) GoldAccent else TextSecondary,
                        fontSize = 9.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
    }
}
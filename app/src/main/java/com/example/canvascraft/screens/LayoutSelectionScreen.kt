package com.example.canvascraft.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class LayoutTemplate(
    val id: Int,
    val name: String,
    val photoCount: Int,
    val description: String
)

val layouts = listOf(
    LayoutTemplate(0, "2 Photos", 2, "Side by side"),
    LayoutTemplate(1, "3 Photos", 3, "One top, two bottom"),
    LayoutTemplate(2, "4 Photos", 4, "2x2 Grid"),
    LayoutTemplate(3, "3 Photos Alt", 3, "Two top, one bottom"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayoutSelectionScreen(onLayoutSelected: (Int) -> Unit) {
    var selected by remember { mutableIntStateOf(-1) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Canvas Craft",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E),
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFF16213E)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Choose a Layout",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(layouts.size) { index ->
                    val layout = layouts[index]
                    val isSelected = selected == index

                    Card(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clickable { selected = index },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(
                            2.dp,
                            if (isSelected) Color(0xFF00D4FF) else Color(0xFF2A2A4A)
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFF0F3460) else Color(0xFF1A1A2E)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            LayoutPreview(layout.id)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                layout.name,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                layout.description,
                                color = Color(0xFFAAAAAA),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { if (selected >= 0) onLayoutSelected(selected) },
                enabled = selected >= 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00D4FF),
                    disabledContainerColor = Color(0xFF2A2A4A)
                )
            ) {
                Text(
                    "Create Collage",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
fun LayoutPreview(layoutId: Int) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF0F3460))
    ) {
        when (layoutId) {
            0 -> {
                Row(
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    repeat(2) {
                        Box(
                            modifier = Modifier.weight(1f).fillMaxHeight()
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                        )
                    }
                }
            }
            1 -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth().weight(1f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        repeat(2) {
                            Box(
                                modifier = Modifier.weight(1f).fillMaxHeight()
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                            )
                        }
                    }
                }
            }
            2 -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    repeat(2) {
                        Row(
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            repeat(2) {
                                Box(
                                    modifier = Modifier.weight(1f).fillMaxHeight()
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                                )
                            }
                        }
                    }
                }
            }
            3 -> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        repeat(2) {
                            Box(
                                modifier = Modifier.weight(1f).fillMaxHeight()
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                            )
                        }
                    }
                    Box(
                        modifier = Modifier.fillMaxWidth().weight(1f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF00D4FF).copy(alpha = 0.5f))
                    )
                }
            }
        }
    }
}
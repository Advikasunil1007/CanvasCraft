package com.example.canvascraft.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.canvascraft.R

data class ImageState(
    val resId: Int,
    var scale: Float = 1f,
    var offset: Offset = Offset.Zero,
    var rotation: Float = 0f
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollageEditorScreen(layoutType: Int, onBack: () -> Unit) {

    val photoCount = when (layoutType) { 0 -> 2; 1, 3 -> 3; else -> 4 }

    val sampleImages = listOf(
        R.drawable.sample1, R.drawable.sample2, R.drawable.sample3,
        R.drawable.sample4, R.drawable.sample5, R.drawable.sample6
    )

    val cellImages = remember {
        mutableStateListOf(*Array(photoCount) { ImageState(sampleImages[it % sampleImages.size]) })
    }

    var selectedCell by remember { mutableIntStateOf(0) }
    var spacing by remember { mutableFloatStateOf(4f) }
    var radius by remember { mutableFloatStateOf(8f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Collage Editor", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1A1A2E))
            )
        },
        containerColor = Color(0xFF16213E)
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            // Collage canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
                    .background(Color(0xFF0F0F0F), RoundedCornerShape(12.dp))
            ) {
                CollageLayout(
                    layoutType = layoutType,
                    cellImages = cellImages,
                    selectedCell = selectedCell,
                    onCellSelected = { selectedCell = it },
                    spacing = spacing,
                    radius = radius
                )
            }

            // Image picker
            Text(
                "Tap cell then pick image:",
                color = Color(0xFFAAAAAA),
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(sampleImages.size) { idx ->
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                val updated = cellImages[selectedCell].copy(
                                    resId = sampleImages[idx],
                                    scale = 1f,
                                    offset = Offset.Zero,
                                    rotation = 0f
                                )
                                cellImages[selectedCell] = updated
                            }
                    ) {
                        Image(
                            painter = painterResource(sampleImages[idx]),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }

            // Sliders
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Spacing", color = Color.White, fontSize = 13.sp, modifier = Modifier.width(70.dp))
                    Slider(
                        value = spacing,
                        onValueChange = { spacing = it },
                        valueRange = 0f..24f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF00D4FF), activeTrackColor = Color(0xFF00D4FF)),
                        modifier = Modifier.weight(1f)
                    )
                    Text("${spacing.toInt()}dp", color = Color(0xFFAAAAAA), fontSize = 12.sp, modifier = Modifier.width(36.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Radius", color = Color.White, fontSize = 13.sp, modifier = Modifier.width(70.dp))
                    Slider(
                        value = radius,
                        onValueChange = { radius = it },
                        valueRange = 0f..32f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF00D4FF), activeTrackColor = Color(0xFF00D4FF)),
                        modifier = Modifier.weight(1f)
                    )
                    Text("${radius.toInt()}dp", color = Color(0xFFAAAAAA), fontSize = 12.sp, modifier = Modifier.width(36.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun CollageLayout(
    layoutType: Int,
    cellImages: List<ImageState>,
    selectedCell: Int,
    onCellSelected: (Int) -> Unit,
    spacing: Float,
    radius: Float
) {
    val gap = spacing.dp
    val cornerRadius = radius.dp

    Box(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        when (layoutType) {
            0 -> Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(gap)) {
                repeat(2) { i ->
                    ImageCell(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        imageState = cellImages[i],
                        isSelected = selectedCell == i,
                        onSelect = { onCellSelected(i) },
                        onTransform = { scale, offset, rotation ->
                            // handled inside
                        },
                        cornerRadius = radius
                    )
                }
            }
            1 -> Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(gap)) {
                ImageCell(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    imageState = cellImages[0],
                    isSelected = selectedCell == 0,
                    onSelect = { onCellSelected(0) },
                    onTransform = { _, _, _ -> },
                    cornerRadius = radius
                )
                Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.spacedBy(gap)) {
                    repeat(2) { i ->
                        ImageCell(
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            imageState = cellImages[i + 1],
                            isSelected = selectedCell == i + 1,
                            onSelect = { onCellSelected(i + 1) },
                            onTransform = { _, _, _ -> },
                            cornerRadius = radius
                        )
                    }
                }
            }
            2 -> Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(gap)) {
                repeat(2) { row ->
                    Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.spacedBy(gap)) {
                        repeat(2) { col ->
                            val i = row * 2 + col
                            ImageCell(
                                modifier = Modifier.weight(1f).fillMaxHeight(),
                                imageState = cellImages[i],
                                isSelected = selectedCell == i,
                                onSelect = { onCellSelected(i) },
                                onTransform = { _, _, _ -> },
                                cornerRadius = radius
                            )
                        }
                    }
                }
            }
            3 -> Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(gap)) {
                Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.spacedBy(gap)) {
                    repeat(2) { i ->
                        ImageCell(
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            imageState = cellImages[i],
                            isSelected = selectedCell == i,
                            onSelect = { onCellSelected(i) },
                            onTransform = { _, _, _ -> },
                            cornerRadius = radius
                        )
                    }
                }
                ImageCell(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    imageState = cellImages[2],
                    isSelected = selectedCell == 2,
                    onSelect = { onCellSelected(2) },
                    onTransform = { _, _, _ -> },
                    cornerRadius = radius
                )
            }
        }
    }
}

@Composable
fun ImageCell(
    modifier: Modifier = Modifier,
    imageState: ImageState,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onTransform: (Float, Offset, Float) -> Unit,
    cornerRadius: Float
) {
    val state = remember(imageState.resId) {
        mutableStateOf(imageState)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius.dp))
            .background(Color(0xFF2A2A4A))
            .border(
                width = if (isSelected) 2.dp else 0.dp,
                color = if (isSelected) Color(0xFF00D4FF) else Color.Transparent,
                shape = RoundedCornerShape(cornerRadius.dp)
            )
            .clickable { onSelect() }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, rotation ->
                    state.value = state.value.copy(
                        scale = (state.value.scale * zoom).coerceIn(0.5f, 5f),
                        offset = state.value.offset + pan,
                        rotation = state.value.rotation + rotation
                    )
                }
            }
    ) {
        Image(
            painter = painterResource(state.value.resId),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(
                    scaleX = state.value.scale,
                    scaleY = state.value.scale,
                    translationX = state.value.offset.x,
                    translationY = state.value.offset.y,
                    rotationZ = state.value.rotation
                )
        )
    }
}
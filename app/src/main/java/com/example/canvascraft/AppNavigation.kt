package com.example.canvascraft

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.canvascraft.screens.LayoutSelectionScreen
import com.example.canvascraft.screens.CollageEditorScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var selectedLayout by remember { mutableStateOf(0) }

    NavHost(navController = navController, startDestination = "layout_selection") {
        composable("layout_selection") {
            LayoutSelectionScreen(
                onLayoutSelected = { layout ->
                    selectedLayout = layout
                    navController.navigate("collage_editor")
                }
            )
        }
        composable("collage_editor") {
            CollageEditorScreen(
                layoutType = selectedLayout,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
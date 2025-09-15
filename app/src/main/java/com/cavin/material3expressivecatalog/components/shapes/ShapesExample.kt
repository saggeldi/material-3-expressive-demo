package com.cavin.material3expressivecatalog.components.shapes

import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun ShapesExample() {
    LoadingIndicator(
        color = Color.Blue,
        polygons = listOf(
            MaterialShapes.SoftBurst,
            MaterialShapes.Cookie9Sided,
            MaterialShapes.Pentagon,
            MaterialShapes.Pill,
            MaterialShapes.Sunny,
            MaterialShapes.Cookie4Sided,
            MaterialShapes.Oval,
            MaterialShapes.Arch,
            MaterialShapes.Arrow,
            MaterialShapes.Boom,
            MaterialShapes.SoftBoom,
            MaterialShapes.Heart,
        )
    )
}
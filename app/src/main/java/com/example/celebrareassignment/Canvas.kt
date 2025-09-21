package com.example.celebrareassignment

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextCanvas(
    modifier: Modifier = Modifier,
    textElements: List<TextElement>,           // list of elements to render
    selectedElementId: String?,                // currently selected element
    viewModel: TextCanvasViewModel             // to update positions / selections
) {
    BoxWithConstraints(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        val canvasWidth = maxWidth
        val canvasHeight = maxHeight
        val density = LocalDensity.current

        textElements.forEach { element ->
            key(element.id) {
                Text(
                    text = element.text,
                    modifier = Modifier
                        .offset(
                            x = with(density) { element.position.x.toDp() },
                            y = with(density) { element.position.y.toDp() }
                        )
                        .clickable {
                            viewModel.selectElement(element.id)
                        }
                        .background(
                            if (element.id == selectedElementId)
                                Color.Blue.copy(alpha = 0.1f)
                            else
                                Color.Transparent,
                            RoundedCornerShape(4.dp)
                        )
                        .padding(4.dp)
                        .pointerInput(element.id) {
                            detectDragGestures(
                                onDragStart = {
                                    viewModel.selectElement(element.id)
                                },
                                onDrag = { change, dragAmount ->
                                    val currentElement = viewModel.textElements.value.find { it.id == element.id }
                                    currentElement?.let {
                                        val newX = (it.position.x + dragAmount.x).coerceIn(
                                            0f,
                                            with(density) { (canvasWidth - 100.dp).toPx() }
                                        )
                                        val newY = (it.position.y + dragAmount.y).coerceIn(
                                            0f,
                                            with(density) { (canvasHeight - 50.dp).toPx() }
                                        )
                                        val newPosition = Offset(newX, newY)
                                        viewModel.updateElementPosition(element.id, newPosition)
                                    }
                                }
                            )
                        },
                    style = TextStyle(
                        fontSize = element.fontSize.sp,
                        fontFamily = element.fontFamily,
                        fontWeight = if (element.isBold) FontWeight.Bold else FontWeight.Normal,
                        fontStyle = if (element.isItalic) FontStyle.Italic else FontStyle.Normal,
                        textDecoration = if (element.isUnderlined) TextDecoration.Underline else TextDecoration.None,
                        color = element.color,
                        textAlign = element.textAlign
                    )
                )
            }
        }
    }
}

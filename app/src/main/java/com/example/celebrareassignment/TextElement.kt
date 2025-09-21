package com.example.celebrareassignment

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign

data class TextElement(
    val id: String,
    var text: String,
    var position: Offset,
    var fontSize: Int = 16,
    var fontFamily: FontFamily = FontFamily.Default,
    var isBold: Boolean = false,
    var isItalic: Boolean = false,
    var isUnderlined: Boolean = false,
    var textAlign: TextAlign = TextAlign.Left,
    var color: Color = Color.Black
)

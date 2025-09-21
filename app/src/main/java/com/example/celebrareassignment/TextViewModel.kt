package com.example.celebrareassignment

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.ViewModel

class TextCanvasViewModel : ViewModel() {
    private val _textElements = mutableStateOf<List<TextElement>>(emptyList())
    val textElements: State<List<TextElement>> = _textElements

    private val _selectedElementId = mutableStateOf<String?>(null)
    val selectedElementId: State<String?> = _selectedElementId

    val selectedElement: TextElement?
        get() = _textElements.value.find { it.id == _selectedElementId.value }

    fun addTextElement(text: String) {
        val newElement = TextElement(
            id = System.currentTimeMillis().toString(),
            text = text,
            position = Offset(50f, 50f)
        )
        _textElements.value = _textElements.value + newElement
        _selectedElementId.value = newElement.id
    }

    fun selectElement(id: String) {
        _selectedElementId.value = id
    }

    fun updateElementPosition(id: String, newPosition: Offset) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(position = newPosition)
            } else {
                element
            }
        }
    }

    fun updateElementFontSize(id: String, newSize: Int) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(fontSize = newSize.coerceIn(8, 72))
            } else {
                element
            }
        }
    }

    fun updateElementFontFamily(id: String, fontFamily: FontFamily) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(fontFamily = fontFamily)
            } else {
                element
            }
        }
    }

    fun toggleBold(id: String) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(isBold = !element.isBold)
            } else {
                element
            }
        }
    }

    fun toggleItalic(id: String) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(isItalic = !element.isItalic)
            } else {
                element
            }
        }
    }

    fun toggleUnderline(id: String) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(isUnderlined = !element.isUnderlined)
            } else {
                element
            }
        }
    }

    fun cycleTextAlign(id: String) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                val nextAlign = when (element.textAlign) {
                    TextAlign.Left -> TextAlign.Center
                    TextAlign.Center -> TextAlign.Right
                    else -> TextAlign.Left
                }
                element.copy(textAlign = nextAlign)
            } else {
                element
            }
        }
    }

    fun updateElementColor(id: String, color: Color) {
        _textElements.value = _textElements.value.map { element ->
            if (element.id == id) {
                element.copy(color = color)
            } else {
                element
            }
        }
    }
}
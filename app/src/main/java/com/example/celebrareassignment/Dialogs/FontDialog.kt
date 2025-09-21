package com.example.celebrareassignment.Dialogs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.celebrareassignment.TextCanvasViewModel
import com.example.celebrareassignment.TextElement

@Composable
fun FontDialog(
    showFontDialog: MutableState<Boolean>, // ✅ mutable state instead of plain Boolean
    viewModel: TextCanvasViewModel,
    selectedElement: TextElement? // ✅ pass the selected element if needed
) {
    val fontFamilies = listOf(
        "Default" to FontFamily.Default,
        "Serif" to FontFamily.Serif,
        "Sans Serif" to FontFamily.SansSerif,
        "Monospace" to FontFamily.Monospace,
        "Cursive" to FontFamily.Cursive
    )

    if (showFontDialog.value) {
        AlertDialog(
            onDismissRequest = { showFontDialog.value = false },
            title = { Text("Choose Font") },
            text = {
                Column {
                    fontFamilies.forEach { (name, family) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedElement?.let { element ->
                                        viewModel.updateElementFontFamily(element.id, family)
                                    }
                                    showFontDialog.value = false
                                }
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = name, fontFamily = family, fontSize = 16.sp)
                        }
                    }
                }
            },
            confirmButton = {}, // optional: leave empty
            dismissButton = {
                TextButton(onClick = { showFontDialog.value = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

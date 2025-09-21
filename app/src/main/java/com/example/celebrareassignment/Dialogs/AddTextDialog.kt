package com.example.celebrareassignment.Dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.celebrareassignment.TextCanvasViewModel

@Composable
fun AddTextDialog(
    showDialog: MutableState<Boolean>,   // controls visibility
    viewModel: TextCanvasViewModel       // to call addTextElement
) {
    var newText by remember { mutableStateOf("") }

    if (showDialog.value) {
        AlertDialog(
            onDismissRequest = { showDialog.value = false },
            title = { Text("Add Text") },
            text = {
                BasicTextField(
                    value = newText,
                    onValueChange = { newText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(Color.Gray.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                        .padding(8.dp),
                    textStyle = TextStyle(fontSize = 16.sp)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newText.isNotBlank()) {
                            viewModel.addTextElement(newText)
                            newText = "" // reset input
                            showDialog.value = false
                        }
                    }
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog.value = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

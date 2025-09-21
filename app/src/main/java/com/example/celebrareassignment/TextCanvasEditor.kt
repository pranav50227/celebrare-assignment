package com.example.celebrareassignment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.celebrareassignment.Dialogs.AddTextDialog
import com.example.celebrareassignment.Dialogs.ColorDialog
import com.example.celebrareassignment.Dialogs.FontDialog


@Composable
fun TextCanvasEditor() {
    val viewModel: TextCanvasViewModel = viewModel()

    val textElements by viewModel.textElements
    val selectedElementId = viewModel.selectedElementId
    val selectedElement = viewModel.selectedElement

    var showAddTextDialog = remember { mutableStateOf(false) }
    var showFontDialog = remember { mutableStateOf(false) }
    var showColorDialog = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        // Header with Undo/Redo buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { /* TODO: Implement undo */ }) {
                Image(
                    painter = painterResource(id = R.drawable.undo_24px),
                    contentDescription = "Undo",
                    colorFilter = ColorFilter.tint(Color.Gray)
                )
            }

            IconButton(onClick = { /* TODO: Implement redo */ }) {
                Image(
                    painter = painterResource(id = R.drawable.redo_24px),
                    contentDescription = "Undo",
                    colorFilter = ColorFilter.tint(Color.Gray)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Apply weight here
            TextCanvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                textElements = textElements,
                selectedElementId = selectedElementId.value,
                viewModel = viewModel
            )

        Spacer(modifier = Modifier.height(16.dp))

        // Control Panel
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Font Family
                    OutlinedButton(
                        onClick = { showFontDialog.value = true },
                        enabled = selectedElement != null
                    ) {
                        Text("Font")
                    }

                    // Font Size Controls
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                selectedElement?.let { element ->
                                    viewModel.updateElementFontSize(element.id, element.fontSize - 1)
                                }
                            },
                            enabled = selectedElement != null
                        ) {
                            Image(
                                    painter = painterResource(id = R.drawable.remove_24px),
                                    contentDescription = "Undo",
                                    colorFilter = ColorFilter.tint(Color.Black)
                                )
                        }

                        Text(
                            text = "${selectedElement?.fontSize ?: 16}",
                            modifier = Modifier.width(20.dp),
                            textAlign = TextAlign.Center
                        )

                        IconButton(
                            onClick = {
                                selectedElement?.let { element ->
                                    viewModel.updateElementFontSize(element.id, element.fontSize + 1)
                                }
                            },
                            enabled = selectedElement != null
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Increase font size" , tint = Color.Black)
                        }
                    }

                    // Bold
                    IconButton(
                        onClick = {
                            selectedElement?.let { element ->
                                viewModel.toggleBold(element.id)
                            }
                        },
                        enabled = selectedElement != null ,
                        modifier = Modifier.width(30.dp)
                    ) {
                        Image(
                                painter = painterResource(id = R.drawable.format_bold_24px),
                                contentDescription = "Undo",
                                colorFilter = ColorFilter.tint(Color.Gray)
                            )
                    }

                    // Italic
                    IconButton(
                        onClick = {
                            selectedElement?.let { element ->
                                viewModel.toggleItalic(element.id)
                            }
                        },
                        enabled = selectedElement != null ,
                        modifier = Modifier.width(30.dp)
                    ) {
                        Image(
                                painter = painterResource(id = R.drawable.format_italic_24px),
                                contentDescription = "Undo",
                                colorFilter = ColorFilter.tint(Color.Gray)
                            )
                    }

                    // Alignment
                    IconButton(
                        onClick = {
                            selectedElement?.let { element ->
                                viewModel.cycleTextAlign(element.id)
                            }
                        },
                        enabled = selectedElement != null
                    ) {
                        Image(
                                painter = painterResource(id = R.drawable.format_align_left_24px),
                                contentDescription = "Undo",
                                colorFilter = ColorFilter.tint(Color.Gray)
                            )
                    }

                    // Underline
                    IconButton(
                        onClick = {
                            selectedElement?.let { element ->
                                viewModel.toggleUnderline(element.id)
                            }
                        },
                        enabled = selectedElement != null
                    ) {
                        Image(
                                painter = painterResource(id = R.drawable.format_underlined_24px),
                                contentDescription = "Undo",
                                colorFilter = ColorFilter.tint(Color.Gray)
                            )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly ,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Color
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(selectedElement?.color ?: Color.Black)
                            .clickable {
                                if (selectedElement != null) showColorDialog.value = true
                            }
                    )

                    // Add Text Button
                    Row(
                        modifier = Modifier
                            .clickable { showAddTextDialog.value = true }
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "T",
                            style = TextStyle(
                                textDecoration = TextDecoration.Underline,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add text", fontSize = 16.sp)
                    }
                }
            }
        }
    }

    // Add Text Dialog
    if (showAddTextDialog.value) {
        AddTextDialog(
            showDialog = showAddTextDialog,
            viewModel = viewModel
        )
    }

    // Font Dialog
    if (showFontDialog.value) {

        FontDialog(
            showFontDialog = showFontDialog,
            viewModel = viewModel,
            selectedElement = selectedElement
        )
    }

    // Color Dialog
    if (showColorDialog.value) {
        ColorDialog(
            showColorDialog = showColorDialog ,
            viewModel = viewModel,
            selectedElement = selectedElement
        )
    }
}
}
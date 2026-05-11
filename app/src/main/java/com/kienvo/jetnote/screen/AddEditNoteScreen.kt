package com.kienvo.jetnote.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FormatColorText
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kienvo.jetnote.model.Note
import com.kienvo.jetnote.ui.theme.NoteColors
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    navController: NavController,
    noteViewModel: NoteViewModel,
    noteId: String?
) {
    val editingNote by noteViewModel.editingNote.collectAsState()

    val parsedId = remember(noteId) {
        noteId
            ?.takeIf { it.isNotBlank() && it != "null" }
            ?.runCatching(UUID::fromString)
            ?.getOrNull()
    }

    LaunchedEffect(parsedId) {
        if (parsedId == null) noteViewModel.startCreateNewNote() else noteViewModel.startEditNote(parsedId)
    }

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var selectedColor by remember { mutableStateOf(NoteColors.first().toArgb()) }
    var titleColor by remember { mutableStateOf(Color.Black.toArgb()) }
    var descColor by remember { mutableStateOf(Color.Black.toArgb()) }
    var isPinned by remember { mutableStateOf(false) }

    LaunchedEffect(editingNote?.id) {
        val note = editingNote
        if (note != null) {
            title = note.title
            description = note.description
            selectedColor = note.color
            titleColor = note.titleColor
            descColor = note.descColor
            isPinned = note.isPinned
        } else {
            // Create new
            title = ""
            description = ""
            selectedColor = NoteColors.first().toArgb()
            titleColor = Color.Black.toArgb()
            descColor = Color.Black.toArgb()
            isPinned = false
        }
    }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var showColorSheet by remember { mutableStateOf(false) }
    // State để mở sheet chọn màu text
    var showTextColorSheet by remember { mutableStateOf(false) }

    val canSave = remember(title, description) {
        title.isNotBlank() || description.isNotBlank()
    }

    // Bảng chọn màu chữ
    val textColors = listOf(Color.Black, Color.White, Color.Red, Color.Blue, Color.DarkGray, Color(0xFF6200EE), Color(0xFF03DAC5))

    if (showColorSheet) {
        ModalBottomSheet(
            onDismissRequest = { showColorSheet = false },
            sheetState = sheetState
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Màu nền ghi chú",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(16.dp))

                @OptIn(ExperimentalLayoutApi::class)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    NoteColors.forEach { color ->
                        val colorInt = color.toArgb()
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (selectedColor == colorInt) 3.dp else 0.dp,
                                    color = if (selectedColor == colorInt) MaterialTheme.colorScheme.primary else Color.Transparent,
                                    shape = CircleShape
                                )
                                .clickable {
                                    selectedColor = colorInt
                                    showColorSheet = false
                                }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    if (showTextColorSheet) {
        ModalBottomSheet(
            onDismissRequest = { showTextColorSheet = false },
            sheetState = sheetState
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Màu chữ Tiêu đề",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(12.dp))
                @OptIn(ExperimentalLayoutApi::class)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    textColors.forEach { color ->
                        val colorInt = color.toArgb()
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (titleColor == colorInt) 3.dp else 1.dp,
                                    color = if (titleColor == colorInt) MaterialTheme.colorScheme.primary else Color.Gray,
                                    shape = CircleShape
                                )
                                .clickable {
                                    titleColor = colorInt
                                }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Màu nội dung phụ",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(12.dp))
                @OptIn(ExperimentalLayoutApi::class)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    textColors.forEach { color ->
                        val colorInt = color.toArgb()
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (descColor == colorInt) 3.dp else 1.dp,
                                    color = if (descColor == colorInt) MaterialTheme.colorScheme.primary else Color.Gray,
                                    shape = CircleShape
                                )
                                .clickable {
                                    descColor = colorInt
                                }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (parsedId == null) "Ghi chú mới" else "Chỉnh sửa") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showTextColorSheet = true }) {
                        Icon(imageVector = Icons.Default.FormatColorText, contentDescription = "Pick text color")
                    }

                    IconButton(onClick = { showColorSheet = true }) {
                        Icon(imageVector = Icons.Default.Palette, contentDescription = "Pick color")
                    }

                    IconButton(onClick = { isPinned = !isPinned }) {
                        Icon(
                            imageVector = if (isPinned) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                            contentDescription = "Pin"
                        )
                    }

                    if (editingNote != null) {
                        IconButton(
                            onClick = {
                                noteViewModel.removeNote(editingNote!!)
                                navController.popBackStack()
                            }
                        ) {
                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }

                    TextButton(
                        enabled = canSave,
                        onClick = {
                            val base = editingNote
                            val noteToSave = if (base == null) {
                                Note(
                                    title = title.trim(),
                                    description = description.trim(),
                                    color = selectedColor,
                                    titleColor = titleColor,
                                    descColor = descColor,
                                    isPinned = isPinned
                                )
                            } else {
                                base.copy(
                                    title = title.trim(),
                                    description = description.trim(),
                                    color = selectedColor,
                                    titleColor = titleColor,
                                    descColor = descColor,
                                    isPinned = isPinned
                                )
                            }
                            noteViewModel.upsertNote(noteToSave)
                            navController.popBackStack()
                        }
                    ) {
                        Text("Lưu")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(selectedColor))
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            TextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Tiêu đề", style = MaterialTheme.typography.titleLarge)
                },
                textStyle = TextStyle(
                    color = Color(titleColor),
                    fontSize = MaterialTheme.typography.titleLarge.fontSize,
                    fontWeight = MaterialTheme.typography.titleLarge.fontWeight,
                    fontStyle = MaterialTheme.typography.titleLarge.fontStyle
                ),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                placeholder = { Text("Ghi chú của bạn...", style = MaterialTheme.typography.bodyLarge) },
                textStyle = TextStyle(
                    color = Color(descColor),
                    fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                    fontWeight = MaterialTheme.typography.bodyLarge.fontWeight,
                    fontStyle = MaterialTheme.typography.bodyLarge.fontStyle
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
        }
    }
}

package com.kienvo.jetnote.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction

@Composable
fun NoteInputText(
    modifier: Modifier = Modifier,
    text: String,
    label: String,
    maxLine: Int = 1,
    onTextChange: (String) -> Unit,
    onImeAction: () -> Unit = {}
) {
    // Công cụ lấy quyền điều khiển bàn phím ảo
    val keyboardController = LocalSoftwareKeyboardController.current

    // NÂNG CẤP: Dùng OutlinedTextField của Material 3 nhìn xịn hơn rất nhiều
    OutlinedTextField(
        value = text,
        onValueChange = onTextChange, // Mỗi khi người dùng gõ, báo về cho thằng cha
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent
        ),
        maxLines = maxLine,
        label = { Text(text = label) },
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Done // Hiển thị nút "Done" (Hoàn tất) trên bàn phím
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                onImeAction() // Chạy hàm tùy chỉnh nếu có
                keyboardController?.hide() // Tự động giấu bàn phím đi
            }
        ),
        modifier = modifier
    )
}

@Composable
fun NoteButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        shape = CircleShape,
        enabled = enabled,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE50914)) // Đỏ Netflix cho máu
    ) {
        Text(text = text, color = Color.White)
    }
}
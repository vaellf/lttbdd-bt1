package com.example.bt1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bt1.ui.theme.Bt1Theme

private val ScreenBackground = Color(0xFFF5F8FC)
private val BorderColor = Color(0xFFD4DDE5)
private val Ink = Color(0xFF15191F)
private val MutedInk = Color(0xFF73777D)
private val Teal = Color(0xFF448F84)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bt1Theme(dynamicColor = false) {
                ProfileScreen(onBack = { finish() })
            }
        }
    }
}

@Composable
private fun ProfileScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("Nguyễn Minh Anh") }
    var studentId by remember { mutableStateOf("SV0123456") }
    var showEditDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .statusBarsPadding()
            .padding(horizontal = 22.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(top = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlineIconButton(label = "Quay lại", onClick = onBack, icon = ProfileIcon.Back)
            OutlineIconButton(
                label = "Chỉnh sửa hồ sơ",
                onClick = { showEditDialog = true },
                icon = ProfileIcon.Edit
            )
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 64.dp)
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = maxHeight * 0.20f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ProfileAvatar()
                Spacer(Modifier.height(12.dp))
                Text(
                    text = name,
                    color = Ink,
                    fontSize = 22.sp,
                    lineHeight = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(1.dp))
                Text(
                    text = studentId,
                    color = MutedInk,
                    fontSize = 17.sp,
                    lineHeight = 23.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }

    if (showEditDialog) {
        EditProfileDialog(
            name = name,
            studentId = studentId,
            onDismiss = { showEditDialog = false },
            onSave = { updatedName, updatedId ->
                name = updatedName
                studentId = updatedId
                showEditDialog = false
            }
        )
    }
}

private enum class ProfileIcon { Back, Edit }

@Composable
private fun OutlineIconButton(label: String, onClick: () -> Unit, icon: ProfileIcon) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(Color(0xFFF8FAFC))
            .border(1.dp, BorderColor, RoundedCornerShape(9.dp))
            .clickable(onClickLabel = label, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.size(18.dp)) {
            val stroke = 1.8.dp.toPx()
            if (icon == ProfileIcon.Back) {
                drawLine(Ink, Offset(size.width * .84f, size.height * .5f), Offset(size.width * .18f, size.height * .5f), stroke, cap = StrokeCap.Round)
                drawLine(Ink, Offset(size.width * .18f, size.height * .5f), Offset(size.width * .46f, size.height * .22f), stroke, cap = StrokeCap.Round)
                drawLine(Ink, Offset(size.width * .18f, size.height * .5f), Offset(size.width * .46f, size.height * .78f), stroke, cap = StrokeCap.Round)
            } else {
                drawRoundRect(Teal, topLeft = Offset(size.width * .14f, size.height * .12f), size = Size(size.width * .72f, size.height * .76f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(size.width * .12f), style = Stroke(stroke))
                drawLine(Teal, Offset(size.width * .34f, size.height * .67f), Offset(size.width * .72f, size.height * .29f), stroke, cap = StrokeCap.Round)
                drawLine(Teal, Offset(size.width * .29f, size.height * .76f), Offset(size.width * .40f, size.height * .72f), stroke, cap = StrokeCap.Round)
            }
        }
    }
}

@Composable
private fun ProfileAvatar() {
    Image(
        painter = painterResource(R.drawable.profile_avatar),
        contentDescription = "Ảnh đại diện của Nguyễn Minh Anh",
        modifier = Modifier
            .size(136.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun EditProfileDialog(
    name: String,
    studentId: String,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var editedName by remember(name) { mutableStateOf(name) }
    var editedId by remember(studentId) { mutableStateOf(studentId) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Chỉnh sửa hồ sơ") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { editedName = it },
                    label = { Text("Họ và tên") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
                )
                OutlinedTextField(
                    value = editedId,
                    onValueChange = { editedId = it },
                    label = { Text("Mã sinh viên") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(editedName.ifBlank { name }, editedId.ifBlank { studentId }) },
                colors = ButtonDefaults.buttonColors(containerColor = Teal)
            ) { Text("Lưu") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F8FC)
@Composable
private fun ProfileScreenPreview() {
    Bt1Theme(dynamicColor = false) {
        ProfileScreen(onBack = {})
    }
}

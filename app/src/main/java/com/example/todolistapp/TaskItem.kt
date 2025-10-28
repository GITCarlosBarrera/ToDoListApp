package com.example.todolistapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import com.example.todolistapp.ui.theme.*

@Composable
fun TaskItem(
    task: Task,
    onToggleDone: () -> Unit,
    onDeleteTask: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggleDone() },
                colors = CheckboxDefaults.colors(
                    checkedColor = HalloweenGreen,
                    uncheckedColor = HalloweenBlack,
                    checkmarkColor = Color.White
                )
            )
            Column(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .weight(1f)
            ) {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.Bold,
                    color = if (task.isDone) TaskDoneGray else HalloweenBlack,
                    style = if (task.isDone)
                        LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough)
                    else LocalTextStyle.current
                )
                if (task.description.isNotBlank()) {
                    Text(
                        text = task.description,
                        color = if (task.isDone) TaskDoneGray else HalloweenBlack,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            IconButton(
                onClick = { onDeleteTask() },
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Delete",
                    tint = HalloweenOrange
                )
            }
        }
    }
}

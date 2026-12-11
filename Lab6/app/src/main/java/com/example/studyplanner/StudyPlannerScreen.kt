package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StudyPlannerRoute(viewModel: StudyPlannerViewModel = viewModel()) {
    var draft by rememberSaveable { mutableStateOf("") }
    Scaffold { padding ->
        StudyPlannerScreen(
            uiState = viewModel.uiState,
            draft = draft,
            onDraftChange = { draft = it },
            onAddTask = {
                viewModel.addTask(draft)
                draft = ""
            },
            modifier = Modifier.padding(padding)
        )
    }
}

@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TaskCount(uiState.tasks.size)
        AddTaskRow(draft, onDraftChange, onAddTask)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(uiState.tasks) { task -> Text("• $task") }
        }
    }
}

@Composable
fun TaskCount(count: Int) {
    val label = if (count == 1) "study task" else "study tasks"
    Text("You have $count $label", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun AddTaskRow(text: String, onTextChange: (String) -> Unit, onAdd: () -> Unit) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onAdd, enabled = text.isNotBlank()) { Text("Add") }
    }
}

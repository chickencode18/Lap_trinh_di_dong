package com.example.th1.smarttasks.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.th1.smarttasks.data.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(taskId: String, onBack: () -> Unit, onDeleted: () -> Unit, vm: DetailVM = viewModel()) {
    val ui by vm.ui.collectAsState()
    LaunchedEffect(taskId) { vm.load(taskId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } },
                actions = {
                    val enabled = ui.task?.id != null && !ui.deleting
                    TextButton(enabled = enabled, onClick = { vm.delete(taskId, onDone = onDeleted) }) {
                        Text(if (ui.deleting) "Deleting..." else "Delete")
                    }
                }
            )
        }
    ) { pad ->
        Box(Modifier.fillMaxSize().padding(pad)) {
            when {
                ui.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                ui.error != null -> Text("Error: ${ui.error}", Modifier.align(Alignment.Center))
                ui.task != null -> DetailContent(ui.task!!)
            }
        }
    }
}

@Composable private fun DetailContent(t: Task) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text(t.title ?: "(No title)", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(4.dp))
            Text(t.description ?: "")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AssistChip(onClick = {}, label = { Text(t.category ?: "Category?") })
                AssistChip(onClick = {}, label = { Text("Status ${t.status ?: "?"}") })
                AssistChip(onClick = {}, label = { Text("Priority ${t.priority ?: "?"}") })
            }
        }
        if (!t.subtasks.isNullOrEmpty()) {
            item { Text("Subtasks", style = MaterialTheme.typography.titleMedium) }
            items(t.subtasks!!) { s ->
                ListItem(
                    headlineContent = { Text(s.title ?: "") },
                    trailingContent = { Checkbox(checked = s.done == true, onCheckedChange = null) }
                )
                Divider()
            }
        }
        if (!t.attachments.isNullOrEmpty()) {
            item { Text("Attachments", style = MaterialTheme.typography.titleMedium) }
            items(t.attachments!!) { a ->
                ListItem(headlineContent = { Text(a.name ?: a.url ?: "") })
                Divider()
            }
        }
    }
}

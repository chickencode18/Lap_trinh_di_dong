package com.example.th1.smarttasks.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.th1.smarttasks.data.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onOpen: (String) -> Unit, vm: HomeVM = viewModel()) {
    val ui by vm.ui.collectAsState()
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("SmartTasks – List") }) }) { pad ->
        Box(Modifier.fillMaxSize().padding(pad)) {
            when {
                ui.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                ui.error != null -> ErrorView(ui.error!!) { vm.refresh() }
                ui.tasks.isEmpty() -> EmptyView()
                else -> TaskList(ui.tasks, onOpen)
            }
        }
    }
}

@Composable private fun EmptyView() {
    Column(Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("No Tasks Yet!", style = MaterialTheme.typography.titleLarge)
        Text("Stay productive—add something to do")
    }
}
@Composable private fun ErrorView(msg: String, onRetry: () -> Unit) {
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("Error: $msg"); Spacer(Modifier.height(12.dp))
        Button(onClick = onRetry) { Text("Retry") }
    }
}
@Composable private fun TaskList(tasks: List<Task>, onOpen: (String) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(tasks) { t -> TaskRow(t) { t.id?.let(onOpen) } }
    }
}
@Composable private fun TaskRow(t: Task, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable { onClick() }) {
        Column(Modifier.padding(14.dp)) {
            Text(t.title ?: "(No title)", style = MaterialTheme.typography.titleMedium,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(6.dp))
            Text(t.description ?: "", maxLines = 2, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AssistChip(onClick = {}, label = { Text("Status: ${t.status ?: "?"}") })
                AssistChip(onClick = {}, label = { Text("Due: ${t.due ?: "--"}") })
            }
        }
    }
}

package com.example.bt1.SV

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bt1.MainScreenVM

// SvScreen.kt
@Composable
fun SvScreen(vm: MainScreenVM) {
    val students by vm.students.collectAsState()
    var name by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Tên sinh viên") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (name.isNotBlank()) {
                    vm.addStudent(name)  // <-- gọi VM để thêm
                    name = ""            // clear input
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) { Text("Thêm") }

        Divider(Modifier.padding(vertical = 12.dp))

        LazyColumn {
            items(students) { s ->
                Text("• ${s.name}", Modifier.padding(vertical = 4.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview3(){
    val vm = remember { MainScreenVM() }
    SvScreen(vm)
}
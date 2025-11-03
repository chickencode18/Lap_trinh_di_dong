package com.example.bt1.DsSach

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
import com.example.bt1.MainScreenVM

// DsSachScreen.kt
@Composable
fun DsSachScreen(vm: MainScreenVM) {
    val books by vm.books.collectAsState()
    var title by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Tên sách") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (title.isNotBlank()) {
                    vm.addBook(title)   // <-- gọi VM để thêm
                    title = ""          // clear input
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) { Text("Thêm") }

        Divider(Modifier.padding(vertical = 12.dp))

        LazyColumn {
            items(books) { b ->
                Text("• ${b.title}", Modifier.padding(vertical = 4.dp))
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview2(){
    val vm = remember { MainScreenVM() }
    DsSachScreen(vm)
}

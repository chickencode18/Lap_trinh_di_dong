package com.example.bt1.Quanly

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bt1.MainScreenVM

@Composable
fun QuanlyScreen(vm : MainScreenVM){
    //val ui by vm.ui.collectAsState()
    val ui by vm.manage.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        //horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Hệ thống\nQuản lý Thư viện",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
            )
        Spacer(modifier = Modifier.height(40.dp))
        Text("Sinh viên", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.padding(10.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ){
            val selectedName = ui.students.firstOrNull { it.id == ui.selectedStudentId }?.name.orEmpty()
            OutlinedTextField(
                value = selectedName,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                singleLine = true

            )
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                onClick = vm::openPickStudent,
                shape = RoundedCornerShape(14.dp),
            ) { Text("Thay đổi")}
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Danh sách sách", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Surface(
            color = Color(0xFFE9E9EC),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (ui.borrowed.isEmpty()) {
                Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Bạn chưa mượn quyển sách nào", fontWeight = FontWeight.SemiBold)
                        Text("Nhấn 'Thêm' để bắt đầu hành trình đọc sách!", color = Color.Gray)
                    }
                }
            }
            else{
                LazyColumn(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(ui.borrowed) { b ->
                        ElevatedCard(
                            shape = RoundedCornerShape(28.dp),
                            elevation = CardDefaults.elevatedCardElevation(6.dp)
                        ) {
                            Row(
                                Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Checkbox(
                                    checked = true, onCheckedChange = {}, enabled = false,
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFFB13B3B),
                                        disabledCheckedColor = Color(0xFFB13B3B)
                                    )
                                )
                                Text(b.title, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }
        Button(
            onClick = vm::openAddBooks,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) { Text("Thêm") }
    }
    // Dialog chọn sinh viên
    if (ui.isPickStudentOpen) {
        AlertDialog(
            onDismissRequest = vm::dismissPickStudent,
            confirmButton = {},
            title = { Text("Chọn sinh viên") },
            text = {
                Column {
                    ui.students.forEach { s ->
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = s.id == ui.selectedStudentId,
                                onClick = { vm.chooseStudent(s.id) }
                            )
                            Text(s.name, Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }
        )
    }

    // Dialog thêm sách
    if (ui.isAddBooksOpen) {
        AlertDialog(
            onDismissRequest = vm::dismissAddBooks,
            confirmButton = { TextButton(onClick = vm::confirmAdd) { Text("Xong") } },
            dismissButton = { TextButton(onClick = vm::dismissAddBooks) { Text("Hủy") } },
            title = { Text("Chọn sách để thêm") },
            text = {
                LazyColumn {
                    items(ui.booksAll) { b ->
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = b.id in ui.toAdd,
                                onCheckedChange = { vm.toggleSelectToAdd(b.id) }
                            )
                            Text(b.title, Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Preview1(){
    val vm = remember { MainScreenVM() }
    QuanlyScreen(vm)
}
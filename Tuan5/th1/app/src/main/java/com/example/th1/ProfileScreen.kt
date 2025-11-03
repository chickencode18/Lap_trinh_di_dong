package com.example.th1

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.auth.FirebaseAuth
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onBackToLogin: () -> Unit) {
    val user = remember { FirebaseAuth.getInstance().currentUser }
    var dob by remember { mutableStateOf("") }
    val ctx = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    TextButton(onClick = onBackToLogin) { Text("Back") }
                }
            )
        }
    ) { inner ->
        Column(
            Modifier.padding(inner).padding(16.dp).fillMaxWidth()
        ) {
            AsyncImage(
                model = user?.photoUrl,
                contentDescription = null,
                modifier = Modifier.size(96.dp).clip(CircleShape)
            )
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = user?.displayName.orEmpty(),
                onValueChange = {}, readOnly = true, label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = user?.email.orEmpty(),
                onValueChange = {}, readOnly = true, label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = dob,
                onValueChange = { dob = it },
                readOnly = true, label = { Text("Date of Birth") },
                trailingIcon = {
                    TextButton(onClick = {
                        val c = Calendar.getInstance()
                        DatePickerDialog(
                            ctx,
                            { _, y, m, d -> dob = "%02d/%02d/%04d".format(d, m + 1, y) },
                            c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    }) { Text("Chọn") }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

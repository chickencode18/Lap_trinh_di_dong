package com.example.th2.ui.theme

import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.th2.R

@Composable
fun LoginScreen() {
    Column (
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Spacer(modifier = Modifier.height(100.dp))
        Icon(
            painter = painterResource(R.drawable.logo),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(140.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text("SmartTasks", color = Color(0xFF2E86FF), fontSize = 35.sp)
        Text("A simple and efficient to-do app", color = Color(0xFF2E86FF))
        Spacer(modifier = Modifier.height(180.dp))
        Text("Welcome", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Ready to explore? Log in to get started")
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {},
        ) { Text("SIGN IN WITH GOOGLE") }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview3(){
    LoginScreen()
}
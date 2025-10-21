package com.example.bt2

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun EmailScreen(nav: NavController, vm: ForgotView) {
    var email by rememberSaveable { mutableStateOf(vm.state.email) }
    Scaffold(topBar = { TopBar("")}) { inner ->
        Column(
            modifier = Modifier.padding(inner).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "",
                modifier = Modifier.size(100.dp)
            )
            Text("SmartTasks", color = Color.Blue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Text("Forget Password?", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Enter your Email, we will send you a verification code.")

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Your Email") },
                value = email,
                onValueChange = { email = it },
                shape = RoundedCornerShape(24.dp),
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Email,
                        contentDescription = null,
                        tint = Color(0xFF9AA0A6)
                    )
                },
            )
            Button(
                onClick = { vm.setEmail(email);nav.navigate(Routes.Otp) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Next") }
            Spacer(Modifier.weight(1f))

            Column(Modifier.fillMaxWidth()) {
                Labeled(vm.state.email, "Email")
                Labeled(vm.state.otp, "OTP")
                Labeled(vm.state.password, "password")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    val nav = rememberNavController()
    val vm = remember { ForgotView() }
    EmailScreen(nav, vm)
}
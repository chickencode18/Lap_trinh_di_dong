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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ConfirmScreen(nav: NavController, vm: ForgotView) {
    Scaffold(topBar = { TopBar("", onBack = { nav.popBackStack() }) }) { inner ->
        Column(
            modifier = Modifier.padding(inner).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.size(88.dp)
            )
            Text("SmartTasks", color = Color.Blue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Text("Confirm", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("We are here to help you!")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = vm.state.email,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        Icons.Outlined.AccountBox,
                        contentDescription = null,
                        tint = Color(0xFF9AA0A6)
                    )
                },
            )
            OutlinedTextField(
                value = vm.state.otp,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Email,
                        contentDescription = null,
                        tint = Color(0xFF9AA0A6)
                    )
                },
            )
            OutlinedTextField(
                value = vm.state.password,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Lock,
                        contentDescription = null,
                        tint = Color(0xFF9AA0A6)
                    )
                },
                visualTransformation = PasswordVisualTransformation()
                //keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            Button(
                onClick = {nav.navigate(Routes.Email) },
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Next") }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun Preview3(){
    val nav = rememberNavController()
    val vm = remember { ForgotView() }
    ConfirmScreen(nav, vm)
}
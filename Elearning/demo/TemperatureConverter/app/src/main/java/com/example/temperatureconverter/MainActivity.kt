package com.example.temperatureconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MainActivityContent() }
    }
}

@Composable
fun ConvertButton(clicked: () -> Unit) {
    Button(onClick = clicked) {
        Text("Convert")
    }
}

@Composable
fun TemperatureText(celsius: Int) {
    val fahrenheit = celsius * 9 / 5.0 + 32
    Text("$celsius Celsius is ${"%.2f".format(fahrenheit)} Fahrenheit")
}

@Composable
fun EnterTemperature(temperature: String, changed: (String) -> Unit) {
    TextField(
        value = temperature,
        onValueChange = changed,
        label = { Text("Enter a temperature in Celsius") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun Header(image: Int, description: String) {
    Image(
        painter = painterResource(image),
        contentDescription = description,
        modifier = Modifier
            .height(180.dp)
            .fillMaxWidth(),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun MainActivityContent() {
    val celsius = remember { mutableStateOf(0) }      // giá trị đã xác thực
    val newCelsius = remember { mutableStateOf("") }  // chuỗi người dùng đang gõ

    // Đổi màu NGAY KHI GÕ nếu hợp lệ; muốn chỉ đổi sau Convert -> dùng celsius.value
    //val tempForTheme = newCelsius.value.toIntOrNull() ?: celsius.value
    val tempForTheme = celsius.value  // <-- bật dòng này nếu chỉ muốn đổi sau Convert

    MaterialTheme(colorScheme = colorSchemeForTemp(tempForTheme)) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Header(R.drawable.sunrise, "sunrise image")

                EnterTemperature(newCelsius.value) { newCelsius.value = it }

                ConvertButton {
                    newCelsius.value.toIntOrNull()?.let { celsius.value = it }
                }

                TemperatureText(celsius.value)
            }
        }
    }
}

@Composable
fun colorSchemeForTemp(tempC: Int) = lightColorScheme(
    primary = when {
        tempC <= 0  -> Color(0xFF1565C0) // lạnh: xanh dương đậm
        tempC <= 15 -> Color(0xFF00897B) // mát: teal
        tempC <= 28 -> Color(0xFF2E7D32) // dễ chịu: xanh lá
        tempC <= 35 -> Color(0xFFEF6C00) // ấm: cam
        else        -> Color(0xFFC62828) // nóng: đỏ
    },
    onPrimary = Color.White,
    background = when {
        tempC <= 0  -> Color(0xFFE3F2FD) // nền xanh nhạt
        tempC <= 15 -> Color(0xFFE0F2F1) // nền teal nhạt
        tempC <= 28 -> Color(0xFFE8F5E9) // nền xanh lá nhạt
        tempC <= 35 -> Color(0xFFFFF3E0) // nền cam nhạt
        else        -> Color(0xFFFFEBEE) // nền đỏ nhạt
    },
    onBackground = Color(0xFF1A1A1A),
    //secondary = Color(0xFF607D8B)
)

@Preview(showBackground = true)
@Composable
fun PreviewMainActivity() {
    MainActivityContent()
}

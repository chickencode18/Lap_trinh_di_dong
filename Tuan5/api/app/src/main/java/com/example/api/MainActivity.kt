package com.example.api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL

// Dùng alias tránh nhầm DOM Text
import androidx.compose.material3.Text as CText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ProductDetailScreen() } }
    }
}

data class ProductDetail(
    val name: String = "(No name)",
    val priceText: String = "",
    val image: String? = null,
    val description: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(onBack: () -> Unit = {}) {
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var product by remember { mutableStateOf<ProductDetail?>(null) }

    // GET đơn giản
    LaunchedEffect(Unit) {
        try {
            val url = "https://mock.apidog.com/m1/890655-872447-default/v2/product"
            val text = withContext(Dispatchers.IO) {
                URL(url).openStream().bufferedReader().use { it.readText() }
            }

            // Có thể là [] hoặc { data/items/products: [] }
            val arr: JSONArray = when {
                text.trim().startsWith("[") -> JSONArray(text)
                else -> {
                    val root = JSONObject(text)
                    root.optJSONArray("data")
                        ?: root.optJSONArray("items")
                        ?: root.optJSONArray("products")
                        ?: JSONArray()
                }
            }

            // Lấy item đầu tiên để show "detail" như hình
            val o = (0 until arr.length())
                .firstOrNull { arr.optJSONObject(it) != null }
                ?.let { arr.getJSONObject(it) } ?: JSONObject()

            val name = o.optString("name", o.optString("title", "(No name)"))
            val price = o.optString("price", o.optString("gia", ""))
            val img = o.optString("image",
                o.optString("thumbnail", o.optString("img", null))
            ).takeIf { it.isNotBlank() }
            val desc = o.optString("description",
                o.optString("desc", o.optString("content", ""))
            )

            product = ProductDetail(
                name = name,
                priceText = if (price.isBlank()) "" else "Giá: $price",
                image = img,
                description = desc
            )
        } catch (e: Exception) {
            error = e.message
        } finally {
            loading = false
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { CText("Product detail") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(
//                            Icons.AutoMirrored.Filled.ArrowBack,
//                            contentDescription = "Back"
//                        )
//                    }
//                }
            )
        }
    ) { p ->
        Box(Modifier.fillMaxSize().padding(p)) {
            when {
                loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                error != null -> CText("Lỗi: $error", Modifier.align(Alignment.Center))
                product != null -> DetailContent(product!!)
                else -> CText("Không có dữ liệu", Modifier.align(Alignment.Center))
            }
        }
    }
}

@Composable
private fun DetailContent(p: ProductDetail) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Ảnh to bo góc giống slide
        if (p.image != null) {
            AsyncImage(
                model = p.image,
                contentDescription = p.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFECECEC)),
                contentAlignment = Alignment.Center
            ) { CText("No Image") }
        }

        Spacer(Modifier.height(12.dp))

        // Tên sp
        CText(
            text = p.name,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(6.dp))

        // Giá màu đỏ (giống hình)
        if (p.priceText.isNotBlank()) {
            CText(
                text = p.priceText,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFFC62828)
            )
        }

        Spacer(Modifier.height(12.dp))

        // Mô tả trong khung xám bo góc
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFF5F5F5)
        ) {
            CText(
                text = if (p.description.isBlank())
                    "Không có mô tả."
                else p.description,
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

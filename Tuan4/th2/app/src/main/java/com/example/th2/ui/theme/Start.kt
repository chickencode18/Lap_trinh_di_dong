package com.example.th2.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.th2.ViewModel.StartVM
import kotlinx.coroutines.launch

@Composable
fun StartScreen(
    vm : StartVM = viewModel(),
    onDone :() -> Unit
){
    val ui = vm.ui
    val pager = rememberPagerState(initialPage = ui.index, pageCount = { ui.pages.size })
    val scope = rememberCoroutineScope()

    LaunchedEffect(pager.currentPage) { vm.setPage(pager.currentPage) }
    LaunchedEffect(ui.index) { if (pager.currentPage != ui.index) scope.launch { pager.scrollToPage(ui.index) } }

    Scaffold (
        containerColor = Color.White,
        topBar = {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Row(Modifier.weight(1f))
                {
                    repeat(ui.pages.size){
                        i ->
                        val active = i == ui.index
                        Box(
                            Modifier.padding(end = 6.dp)
                                .size(if (active) 10.dp else 8.dp)
                                .clip(CircleShape)
                                .background(if(active) Color.Blue else Color.Gray)
                        )
                    }
                }
                TextButton(onClick = {vm.skipToEnd()}) { Text("Skip") }
            }
        },
        bottomBar = {
            BottomAppBar(containerColor = Color.White) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    if (ui.index > 0) {
                        FilledIconButton(
                            onClick = { vm.back() },
                            shape = CircleShape,
                            modifier = Modifier.size(48.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color(
                                    0xFFE8F0FE
                                )
                            )
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                null,
                                tint = Color(0xFF2E86FF)
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Button(
                        onClick = { if (vm.isLast()) onDone() else vm.next() },
                        modifier = Modifier.weight(1f).height(52.dp),
                        shape = RoundedCornerShape(26.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E86FF))
                    ) {
                        Text(if (vm.isLast()) "Get Started" else "Next", color = Color.White)
                    }
                }
            }
        }
    ){ inner ->
        Column (
            modifier = Modifier.padding(inner).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            HorizontalPager(state = pager, modifier = Modifier.weight(1f)) { idx ->
                val p = ui.pages[idx]
                Column (
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    //verticalArrangement = Arrangement.SpaceEvenly
                ){
                    Icon(painterResource(p.imageRes),null,tint= Color.Unspecified, modifier = Modifier.size(240.dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 12.dp)) {
                        Text(p.title, style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(16.dp))
                        Text(p.description, color = Color(0xFF6B7280), textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview2(){
    StartScreen {  }
}
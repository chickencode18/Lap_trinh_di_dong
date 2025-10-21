package com.example.th2.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.th2.Model.Page
import com.example.th2.R

data class StartUiState(
    val pages: List<Page> = emptyList(),
    val index: Int = 0
)

class StartVM : ViewModel() {
    var ui by mutableStateOf(
        StartUiState(
            pages = listOf(
                Page(
                    "Easy Time Management",
                    "With management based on priority and daily tasks, it will give you convenience in managing and determining the tasks that must be done first",
                    R.drawable.b1
                ),
                Page(
                    "Increase Work Effectiveness",
                    "Time management and the determination of more important tasks will give your job statistics better and always improve",
                    R.drawable.b2
                ),
                Page(
                    "Reminder Notification",
                    "The advantage of this application is that it also provides reminders for you so you don't forget to keep doing your assignments well and according to the time you have set",
                    R.drawable.b3
                )
            )
        )
    )
        private set

    fun next() { if (ui.index < ui.pages.lastIndex) ui = ui.copy(index = ui.index + 1) }
    fun back() { if (ui.index > 0) ui = ui.copy(index = ui.index - 1) }
    fun skipToEnd() { ui = ui.copy(index = ui.pages.lastIndex) }
    fun setPage(i: Int) { ui = ui.copy(index = i.coerceIn(0, ui.pages.lastIndex)) }
    fun isLast() = ui.index == ui.pages.lastIndex
}
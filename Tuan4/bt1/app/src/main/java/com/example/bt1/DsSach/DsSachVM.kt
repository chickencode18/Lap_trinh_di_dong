package com.example.bt1.DsSach

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bt1.Model.Sach
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
class DsSachVM : ViewModel() {
    private val _books = MutableStateFlow<List<Sach>>(emptyList())
    val books: StateFlow<List<Sach>> = _books
    private var nextBookId = 0L
    fun addBook(title: String) = viewModelScope.launch {
        val t = title.trim(); if (t.isEmpty()) return@launch
        nextBookId += 1
        _books.update { it + Sach(nextBookId, t) }
    }
}
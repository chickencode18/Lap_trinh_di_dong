package com.example.bt1.SV

import androidx.lifecycle.ViewModel
import com.example.bt1.Model.SinhVien
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SvVM : ViewModel() {
    private val _students = MutableStateFlow<List<SinhVien>>(emptyList())
    val students: StateFlow<List<SinhVien>> = _students
    private var nextStudentId = 0L

    fun addStudent(name: String) = viewModelScope.launch {
        val n = name.trim(); if (n.isEmpty()) return@launch
        nextStudentId += 1
        _students.update { it + SinhVien(nextStudentId, n) } // <-- thêm SV vào list
    }
}
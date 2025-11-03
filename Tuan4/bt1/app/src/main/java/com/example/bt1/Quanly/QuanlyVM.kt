package com.example.bt1.Quanly

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bt1.Model.Sach
import com.example.bt1.Model.SinhVien
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class ManageUiState(
    val students: List<SinhVien> = emptyList(),
    val booksAll: List<Sach> = emptyList(),
    val selectedStudentId: Long? = null,
    val borrowed: List<Sach> = emptyList(),
    val isPickStudentOpen: Boolean = false,
    val isAddBooksOpen: Boolean = false,
    val toAdd: Set<Long> = emptySet()
)
class QuanlyVM : ViewModel() {
    private val _books = MutableStateFlow<List<Sach>>(emptyList())
    val books: StateFlow<List<Sach>> = _books
    private val _students = MutableStateFlow<List<SinhVien>>(emptyList())
    val students: StateFlow<List<SinhVien>> = _students

    private val borrowMap = mutableMapOf<Long, MutableSet<Long>>() // SV -> set(bookId)
    private var nextBookId = 0L
    private var nextStudentId = 0L

    // ===== state riêng cho màn Quản lý =====
    private val _ui = MutableStateFlow(ManageUiState())
    val ui: StateFlow<ManageUiState> = _ui

    init {
        // Khi list sách/SV đổi (do tab khác thêm), cập nhật UI quản lý
        viewModelScope.launch {
            combine(students, books) { st, bk -> st to bk }.collect { (st, bk) ->
                _ui.update { s ->
                    val sel = s.selectedStudentId?.takeIf { id -> st.any { it.id == id } }
                    s.copy(
                        students = st,
                        booksAll = bk,
                        selectedStudentId = sel,
                        borrowed = sel?.let { getBorrowed(it) } ?: emptyList()
                    )
                }
            }
        }
    }

    // ===== API cho 2 tab thêm dữ liệu =====
    fun addBook(title: String) = viewModelScope.launch {
        val t = title.trim(); if (t.isEmpty()) return@launch
        nextBookId += 1; _books.update { it + Sach(nextBookId, t) }
    }
    fun addStudent(name: String) = viewModelScope.launch {
        val n = name.trim(); if (n.isEmpty()) return@launch
        nextStudentId += 1; _students.update { it + SinhVien(nextStudentId, n) }
    }

    // ===== Nghiệp vụ của màn Quản lý =====
    private fun getBorrowed(studentId: Long): List<Sach> {
        val ids = borrowMap[studentId].orEmpty()
        return _books.value.filter { it.id in ids }
    }

    fun openPickStudent()  = _ui.update { it.copy(isPickStudentOpen = true) }
    fun dismissPickStudent() = _ui.update { it.copy(isPickStudentOpen = false) }
    fun chooseStudent(id: Long) = _ui.update { s ->
        s.copy(selectedStudentId = id, borrowed = getBorrowed(id), isPickStudentOpen = false)
    }

    fun openAddBooks()    = _ui.update { it.copy(isAddBooksOpen = true, toAdd = emptySet()) }
    fun dismissAddBooks() = _ui.update { it.copy(isAddBooksOpen = false, toAdd = emptySet()) }
    fun toggleSelectToAdd(bookId: Long) = _ui.update { s ->
        val next = if (bookId in s.toAdd) s.toAdd - bookId else s.toAdd + bookId
        s.copy(toAdd = next)
    }
    fun confirmAdd() = _ui.update { s ->
        val sid = s.selectedStudentId ?: return@update s
        if (s.toAdd.isNotEmpty()) borrowMap.getOrPut(sid) { mutableSetOf() }.addAll(s.toAdd)
        s.copy(borrowed = getBorrowed(sid), isAddBooksOpen = false, toAdd = emptySet())
    }
}

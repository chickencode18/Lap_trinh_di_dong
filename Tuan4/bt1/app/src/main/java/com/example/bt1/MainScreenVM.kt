package com.example.bt1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bt1.Model.Sach
import com.example.bt1.Model.SinhVien
import kotlinx.coroutines.flow.*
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

class MainScreenVM : ViewModel() {
    // dữ liệu dùng chung cho tất cả màn (RAM, tắt app là mất)
    private val _books = MutableStateFlow<List<Sach>>(emptyList())
    val books: StateFlow<List<Sach>> = _books

    private val _students = MutableStateFlow<List<SinhVien>>(emptyList())
    val students: StateFlow<List<SinhVien>> = _students

    private var nextBookId = 0L
    private var nextStudentId = 0L

    // map: sinhVienId -> set(bookId) đã mượn
    private val borrowMap = mutableMapOf<Long, MutableSet<Long>>()

    // state riêng cho màn Quản lý
    private val _manage = MutableStateFlow(ManageUiState())
    val manage: StateFlow<ManageUiState> = _manage

    init {
        // Đồng bộ Quản lý khi list sách/SV đổi (do tab khác thêm)
        viewModelScope.launch {
            combine(students, books) { st, bk -> st to bk }.collect { (st, bk) ->
                _manage.update { s ->
                    val sel = s.selectedStudentId?.takeIf { id -> st.any { it.id == id } }
                    s.copy(
                        students = st,
                        booksAll = bk,
                        selectedStudentId = sel,
                        borrowed = sel?.let { borrowedOf(it) } ?: emptyList()
                    )
                }
            }
        }
    }

    // === APIs cho DS Sách / Sinh viên ===
    fun addBook(title: String) = viewModelScope.launch {
        val t = title.trim(); if (t.isEmpty()) return@launch
        nextBookId += 1
        _books.update { it + Sach(nextBookId, t) }
    }
    fun addStudent(name: String) = viewModelScope.launch {
        val n = name.trim(); if (n.isEmpty()) return@launch
        nextStudentId += 1
        _students.update { it + SinhVien(nextStudentId, n) }
    }

    // === Nghiệp vụ màn Quản lý ===
    private fun borrowedOf(studentId: Long): List<Sach> {
        val ids = borrowMap[studentId].orEmpty()
        return _books.value.filter { it.id in ids }
    }
    fun openPickStudent()   = _manage.update { it.copy(isPickStudentOpen = true) }
    fun dismissPickStudent()= _manage.update { it.copy(isPickStudentOpen = false) }
    fun chooseStudent(id: Long) = _manage.update { s ->
        s.copy(selectedStudentId = id, borrowed = borrowedOf(id), isPickStudentOpen = false)
    }
    fun openAddBooks()      = _manage.update { it.copy(isAddBooksOpen = true, toAdd = emptySet()) }
    fun dismissAddBooks()   = _manage.update { it.copy(isAddBooksOpen = false, toAdd = emptySet()) }
    fun toggleSelectToAdd(bookId: Long) = _manage.update { s ->
        val next = if (bookId in s.toAdd) s.toAdd - bookId else s.toAdd + bookId
        s.copy(toAdd = next)
    }
    fun confirmAdd() = _manage.update { s ->
        val sid = s.selectedStudentId ?: return@update s
        if (s.toAdd.isNotEmpty()) borrowMap.getOrPut(sid) { mutableSetOf() }.addAll(s.toAdd)
        s.copy(borrowed = borrowedOf(sid), isAddBooksOpen = false, toAdd = emptySet())
    }
}

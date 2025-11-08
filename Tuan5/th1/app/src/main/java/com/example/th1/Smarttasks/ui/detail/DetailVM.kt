package com.example.th1.smarttasks.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.th1.smarttasks.data.SmartTasksRepository
import com.example.th1.smarttasks.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class DetailUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val task: Task? = null,
    val deleting: Boolean = false
)

class DetailVM(private val repo: SmartTasksRepository = SmartTasksRepository()) : ViewModel() {
    private val _ui = MutableStateFlow(DetailUiState())
    val ui: StateFlow<DetailUiState> = _ui

    fun load(id: String) {
        _ui.value = DetailUiState(loading = true)
        viewModelScope.launch {
            repo.fetchTask(id)
                .onSuccess { _ui.value = DetailUiState(loading = false, task = it) }
                .onFailure { _ui.value = DetailUiState(loading = false, error = it.message) }
        }
    }

    fun delete(id: String, onDone: () -> Unit) {
        _ui.value = _ui.value.copy(deleting = true)
        viewModelScope.launch {
            repo.deleteTask(id)
                .onSuccess { onDone() }
                .onFailure { _ui.value = _ui.value.copy(deleting = false, error = it.message) }
        }
    }
}

package com.example.th1.smarttasks.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.th1.smarttasks.data.SmartTasksRepository
import com.example.th1.smarttasks.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val tasks: List<Task> = emptyList()
)

class HomeVM(private val repo: SmartTasksRepository = SmartTasksRepository()) : ViewModel() {
    private val _ui = MutableStateFlow(HomeUiState())
    val ui: StateFlow<HomeUiState> = _ui

    init { refresh() }

    fun refresh() {
        _ui.value = HomeUiState(loading = true)
        viewModelScope.launch {
            repo.fetchTasks()
                .onSuccess { _ui.value = HomeUiState(loading = false, tasks = it) }
                .onFailure { _ui.value = HomeUiState(loading = false, error = it.message) }
        }
    }
}

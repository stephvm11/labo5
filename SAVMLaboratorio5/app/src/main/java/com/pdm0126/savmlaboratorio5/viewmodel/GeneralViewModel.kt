package com.pdm0126.savmlaboratorio5.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm0126.savmlaboratorio5.data.InitDatabase
import com.pdm0126.savmlaboratorio5.data.TaskDao
import com.pdm0126.savmlaboratorio5.model.Task
import com.pdm0126.savmlaboratorio5.model.toEntity
import com.pdm0126.savmlaboratorio5.model.toModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GeneralViewModel(private val taskDao: TaskDao = InitDatabase.database.taskDao()) :
    ViewModel() {
    val tasks: StateFlow<List<Task>> = taskDao.getAllPosts().map { entityList ->
        entityList.map { entity -> entity.toModel() }
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(task: Task) {
        viewModelScope.launch {
            taskDao.insertPost(task.toEntity())
        }
    }
}
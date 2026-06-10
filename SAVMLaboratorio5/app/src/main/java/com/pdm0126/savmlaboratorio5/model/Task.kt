package com.pdm0126.savmlaboratorio5.model

import com.pdm0126.savmlaboratorio5.data.TaskEntity
import java.util.Date

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val endDate: Date = Date(),
    val isCompleted: Boolean = false
    )

fun TaskEntity.toModel(): Task{
    return Task(
        id = id,
        title = title,
        description = description,
        endDate = Date(endDate),
        isCompleted = isCompleted
    )
}

fun Task.toEntity(): TaskEntity{
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        endDate = endDate.time,
        isCompleted = isCompleted
    )
}

package com.example.repository

import com.example.models.Task
import com.example.models.TaskRequest

object TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun getAll(): List<Task> {
        return tasks.toList()
    }

    fun getById(id: Int): Task? {
        return tasks.find { it.id == id }
    }

    fun add(task: Task): Task {
        val newTask = if (task.id == 0) {
            task.copy(id = nextId++)
        } else {
            if (task.id >= nextId) {
                nextId = task.id + 1
            }
            task
        }
        tasks.add(newTask)
        return newTask
    }

    fun add(taskRequest: TaskRequest): Task {
        val newTask = Task(
            id = nextId++,
            content = taskRequest.content,
            isDone = taskRequest.isDone
        )
        tasks.add(newTask)
        return newTask
    }

    fun update(id: Int, updatedTask: Task): Boolean {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks[index] = updatedTask.copy(id = id)
            return true
        }
        return false
    }

    fun delete(id: Int): Boolean {
        return tasks.removeIf { it.id == id }
    }
}

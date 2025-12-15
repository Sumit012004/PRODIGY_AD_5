package com.example.todoapp

data class Task(val id: Long, var text: String, var isDone: Boolean = false)
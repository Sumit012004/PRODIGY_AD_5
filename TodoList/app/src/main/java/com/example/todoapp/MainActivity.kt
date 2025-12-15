package com.example.todoapp

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var todoList: RecyclerView
    private lateinit var newTaskInput: EditText
    private lateinit var addTaskButton: FloatingActionButton

    private val tasks = mutableListOf<Task>()
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        todoList = findViewById(R.id.todo_list)
        newTaskInput = findViewById(R.id.new_task_input)
        addTaskButton = findViewById(R.id.add_task_button)

        tasks.add(Task(1, "Buy groceries"))
        tasks.add(Task(2, "Walk the dog"))
        tasks.add(Task(3, "Do laundry", true))

        taskAdapter = TaskAdapter(
            tasks,
            onTaskUpdated = { task ->
                // Handle task updates in the future (e.g., save to a database)
            },
            onTaskDeleted = { task ->
                tasks.remove(task)
                taskAdapter.notifyDataSetChanged()
            }
        )

        todoList.adapter = taskAdapter
        todoList.layoutManager = LinearLayoutManager(this)

        addTaskButton.setOnClickListener {
            val taskText = newTaskInput.text.toString()
            if (taskText.isNotEmpty()) {
                val newId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                val newTask = Task(newId, taskText)
                tasks.add(newTask)
                taskAdapter.notifyItemInserted(tasks.size - 1)
                newTaskInput.text.clear()
            }
        }
    }
}
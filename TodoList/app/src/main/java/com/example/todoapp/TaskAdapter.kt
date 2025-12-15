package com.example.todoapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onTaskUpdated: (Task) -> Unit,
    private val onTaskDeleted: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.bind(task)
    }

    override fun getItemCount() = tasks.size

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val taskText: EditText = itemView.findViewById(R.id.task_text)
        private val deleteButton: ImageButton = itemView.findViewById(R.id.delete_button)
        private val isDone: CheckBox = itemView.findViewById(R.id.is_done)

        fun bind(task: Task) {
            taskText.setText(task.text)
            isDone.isChecked = task.isDone

            isDone.setOnCheckedChangeListener { _, isChecked ->
                task.isDone = isChecked
                onTaskUpdated(task)
            }

            deleteButton.setOnClickListener {
                onTaskDeleted(task)
            }
        }
    }
}
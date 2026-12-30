package com.example.todo_app

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    val tasks = mutableListOf<Task>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.taskInput)
        val adBtn = findViewById<Button>(R.id.addButton)
        val container = findViewById<LinearLayout>(R.id.taskContainer)
        val clrBtn = findViewById<Button>(R.id.clearbtn)

        adBtn.setOnClickListener {
            val taskText = input.text.toString().trim()
            if (taskText.isNotEmpty()){
                val taskObj = Task(taskText)

                if (tasks.contains(taskObj)){
                    Toast.makeText(this, "Task already exists!", Toast.LENGTH_SHORT).show()
                }
                else{
                    tasks.add(taskObj)
                    Log.d("MainActivity","${tasks}")

                    val checkBox = CheckBox(this)
                    checkBox.text = taskObj.taskName
                    checkBox.textSize = 17f
                    checkBox.setTextColor(Color.BLACK)
                    checkBox.setBackgroundColor(Color.WHITE)

                    container.addView(checkBox)
                    input.text.clear()
                }
            }
            else{
                Toast.makeText(this, "Please enter a task!",Toast.LENGTH_SHORT).show()
            }
        }

        clrBtn.setOnClickListener {
            container.removeAllViews()
            tasks.clear()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
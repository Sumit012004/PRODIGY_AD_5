package com.example.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.progressindicator.CircularProgressIndicator

class MainActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var startButton: Button
    private lateinit var pauseButton: Button
    private lateinit var resetButton: Button
    private lateinit var progressCircular: CircularProgressIndicator

    private var isRunning = false
    private var timeInMillis: Long = 0
    private var startTime: Long = 0
    private var timeBuff: Long = 0
    private var updateTime: Long = 0

    private val handler = Handler(Looper.getMainLooper())
    private lateinit var runnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        timerText = findViewById(R.id.timer_text)
        startButton = findViewById(R.id.start_button)
        pauseButton = findViewById(R.id.pause_button)
        resetButton = findViewById(R.id.reset_button)
        progressCircular = findViewById(R.id.progress_circular)

        progressCircular.max = 60000 // 60 seconds

        runnable = object : Runnable {
            override fun run() {
                timeInMillis = SystemClock.uptimeMillis() - startTime
                updateTime = timeBuff + timeInMillis
                val secs = (updateTime / 1000)
                val mins = secs / 60
                val milliseconds = updateTime % 1000
                timerText.text = String.format("%02d:%02d:%03d", mins, secs % 60, milliseconds)
                progressCircular.progress = (updateTime % 60000).toInt()
                handler.postDelayed(this, 0)
            }
        }

        startButton.setOnClickListener {
            if (!isRunning) {
                startTime = SystemClock.uptimeMillis()
                handler.postDelayed(runnable, 0)
                isRunning = true
            }
        }

        pauseButton.setOnClickListener {
            if (isRunning) {
                timeBuff += timeInMillis
                handler.removeCallbacks(runnable)
                isRunning = false
            }
        }

        resetButton.setOnClickListener {
            timeInMillis = 0L
            startTime = 0L
            timeBuff = 0L
            updateTime = 0L
            timerText.text = "00:00:000"
            progressCircular.progress = 0
            if (isRunning) {
                handler.removeCallbacks(runnable)
                isRunning = false
            }
        }
    }
}
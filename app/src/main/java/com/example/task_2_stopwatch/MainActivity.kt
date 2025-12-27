package com.example.task_2_stopwatch

import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.Chronometer
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

class MainActivity : ComponentActivity() {
    private val chronometer by lazy { findViewById<Chronometer>(R.id.stopwatch) }
    private val buttonStart by lazy { findViewById<Button>(R.id.start_button) }
    private val buttonPause by lazy { findViewById<Button>(R.id.pause_button) }
    private val buttonReset by lazy { findViewById<Button>(R.id.reset_button) }

    private var chronometerRunning = false
    private var offset: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.stopwatch_layout)
        if (savedInstanceState != null) {
            offset = savedInstanceState.getLong(OFFSET_KEY)
            chronometerRunning = savedInstanceState.getBoolean(RUNNING_KEY)
            if (chronometerRunning) {
                chronometer.base = savedInstanceState.getLong(BASE_KEY)
                chronometer.start()
            } else setBaseTime()
        }

        buttonStart.setOnClickListener {
            if (!chronometerRunning) {
                setBaseTime()
                chronometer.start()
                chronometerRunning = true
            }
        }

        buttonPause.setOnClickListener {
            if (chronometerRunning) {
                saveOffset()
                chronometer.stop()
                chronometerRunning = false
            }
        }

        buttonReset.setOnClickListener {
            offset = 0
            setBaseTime()
        }

    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putLong(OFFSET_KEY, offset)
        outState.putBoolean(RUNNING_KEY, chronometerRunning)
        outState.putLong(BASE_KEY, chronometer.base)
        super.onSaveInstanceState(outState)
    }

    fun setBaseTime() {
        chronometer.base = SystemClock.elapsedRealtime() - offset
    }
    fun saveOffset() {
        offset = SystemClock.elapsedRealtime() - chronometer.base
    }

    override fun onPause() {
        super.onPause()
        if (chronometerRunning) {
            saveOffset()
            chronometer.stop()
        }
    }
    override fun onResume() {
        super.onResume()
        if (chronometerRunning) {
            setBaseTime()
            chronometer.start()
            offset = 0
        }
    }

    companion object{
        private const val OFFSET_KEY = "offset"
        private const val RUNNING_KEY = "running"
        private const val BASE_KEY = "base"
    }
}

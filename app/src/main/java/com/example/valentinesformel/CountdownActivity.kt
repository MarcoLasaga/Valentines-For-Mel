package com.example.valentinesformel

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class CountdownActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_countdown)1

        val textView = findViewById<TextView>(R.id.countdownText)

        val target = Calendar.getInstance()
        target.set(2026, Calendar.FEBRUARY, 14)

        val diff = target.timeInMillis - System.currentTimeMillis()

        object : CountDownTimer(diff, 1000) {

            override fun onTick(millisUntilFinished: Long) {

                val days = millisUntilFinished / (1000 * 60 * 60 * 24)
                val hours = (millisUntilFinished / (1000 * 60 * 60)) % 24
                val minutes = (millisUntilFinished / (1000 * 60)) % 60

                textView.text =
                    "Valentine's Day in:\n$days days $hours hours $minutes minutes ❤️"
            }

            override fun onFinish() {
                textView.text = "Happy Valentine's Day ❤️"
            }

        }.start()
    }
}

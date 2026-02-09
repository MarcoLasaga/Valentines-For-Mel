package com.example.valentinesformel

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        mediaPlayer = MediaPlayer.create(this, R.raw.romantic_music)
        mediaPlayer.isLooping = true
        mediaPlayer.start()

        findViewById<Button>(R.id.btnLoveLetter).setOnClickListener {
            startActivity(Intent(this, LoveLetterActivity::class.java))
        }

        findViewById<Button>(R.id.btnGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        findViewById<Button>(R.id.btnCountdown).setOnClickListener {
            startActivity(Intent(this, CountdownActivity::class.java))
        }
    }

    override fun onDestroy() {
        mediaPlayer.release()
        super.onDestroy()
    }
}

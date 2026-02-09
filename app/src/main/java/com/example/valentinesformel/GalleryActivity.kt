package com.example.valentinesformel

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class GalleryActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView

    private val images = arrayOf(
        R.drawable.photo1,
        R.drawable.photo2,
        R.drawable.photo3
    )

    private var index = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        imageView = findViewById(R.id.imageView)

        imageView.setOnClickListener {
            index = (index + 1) % images.size
            imageView.setImageResource(images[index])
        }
    }
}

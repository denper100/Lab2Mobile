package com.example.lab2mobile

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Класс данных для произведения искусства
    data class Artwork(
        val imageResId: Int,
        val titleResId: Int,
        val artistResId: Int,
        val descResId: Int
    )

    // Коллекция произведений (минимум 3-5)
    private val artworks = listOf(
        Artwork(R.drawable.art1, R.string.art1_title, R.string.art1_artist, R.string.art1_desc),
        Artwork(R.drawable.art2, R.string.art2_title, R.string.art2_artist, R.string.art2_desc),
        Artwork(R.drawable.art3, R.string.art3_title, R.string.art3_artist, R.string.art3_desc)
    )

    private var currentIndex = 0
    private lateinit var imageView: ImageView
    private lateinit var textTitle: TextView
    private lateinit var textArtist: TextView
    private lateinit var btnPrevious: Button
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация views
        imageView = findViewById(R.id.imageView)
        textTitle = findViewById(R.id.textTitle)
        textArtist = findViewById(R.id.textArtist)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnNext = findViewById(R.id.btnNext)

        // Восстановление состояния при повороте
        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt("currentIndex", 0)
        }

        // Отображение текущего экспоната
        updateArtwork()

        // Обработчики кнопок
        btnPrevious.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateArtwork()
            }
        }

        btnNext.setOnClickListener {
            if (currentIndex < artworks.size - 1) {
                currentIndex++
                updateArtwork()
            }
        }
    }

    // Сохранение состояния при повороте
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentIndex", currentIndex)
    }

    // Обновление UI
    private fun updateArtwork() {
        val artwork = artworks[currentIndex]

        imageView.setImageResource(artwork.imageResId)
        imageView.contentDescription = getString(artwork.descResId)
        textTitle.text = getString(artwork.titleResId)
        textArtist.text = getString(artwork.artistResId)

        // Обновление состояния кнопок
        btnPrevious.isEnabled = currentIndex > 0
        btnNext.isEnabled = currentIndex < artworks.size - 1
    }
}
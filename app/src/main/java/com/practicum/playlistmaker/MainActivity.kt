package com.practicum.playlistmaker

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val settingsButton = findViewById<Button>(R.id.settings_button)
        val mediaButton = findViewById<Button>(R.id.media_button)
        val searchButton = findViewById<Button>(R.id.search_button)

        searchButton.setOnClickListener {
            openActivity(SearchActivity::class.java)
        }
        mediaButton.setOnClickListener {
            openActivity(MediaActivity::class.java)
        }
        settingsButton.setOnClickListener {
            openActivity(SettingsActivity::class.java)
        }
    }


    private fun openActivity(activityClass: Class<*>) {
        startActivity(Intent(this, activityClass))
    }
}
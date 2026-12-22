package com.practicum.playlistmaker

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val backButton = findViewById<ImageButton>(R.id.back_button)
        val shareButton = findViewById<ImageButton>(R.id.share_button)
        val supportButton = findViewById<ImageButton>(R.id.support_button)
        val userAgreement = findViewById<ImageButton>(R.id.agreement_button)

        backButton.setOnClickListener {
            finish()
        }

        shareButton.setOnClickListener {
            share()
        }
        supportButton.setOnClickListener {
            support()
        }
        userAgreement.setOnClickListener {
            agreement()
        }
    }


    private fun share() {
        val uri = getString(R.string.uri_android_developer)

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, uri)
        }

        startActivity(Intent.createChooser(intent, R.string.share_title.toString()))
    }

    private fun support() {

        val email = getString(R.string.email)
        val subject = getString(R.string.subject_email)
        val body = getString(R.string.body_email)


        val intent = Intent(Intent.ACTION_SEND).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        startActivity(intent)
    }

    private fun agreement() {
        val offerUrl = getString(R.string.offer_uri)

        val intent = Intent(Intent.ACTION_VIEW, offerUrl.toUri())
        startActivity(intent)
    }

}

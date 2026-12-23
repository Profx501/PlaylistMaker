package com.practicum.playlistmaker

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {


    @SuppressLint("MissingInflatedId", "UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val backButton = findViewById<ImageButton>(R.id.back_button)
        val shareButton = findViewById<ImageButton>(R.id.share_button)
        val supportButton = findViewById<ImageButton>(R.id.support_button)
        val userAgreement = findViewById<ImageButton>(R.id.agreement_button)
        val switchButton = findViewById<Switch>(R.id.switch_button)

        setSwitchColor(switchButton)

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


    private fun setSwitchColor(@SuppressLint("UseSwitchCompatOrMaterialCode") switch: Switch) {
        switch.thumbTintList = ColorStateList(
            arrayOf(
                intArrayOf(android.R.attr.state_checked),
                intArrayOf()
            ),
            intArrayOf(
                ContextCompat.getColor(this, R.color.blue),
                ContextCompat.getColor(this, R.color.green)
            )
        )
        switch.trackTintList = ColorStateList(
            arrayOf(
                intArrayOf(android.R.attr.state_checked),
                intArrayOf()
            ),
            intArrayOf(
                ContextCompat.getColor(this, R.color.blue_200),
                ContextCompat.getColor(this, R.color.green)
            )
        )
    }


    private fun share() {
        val uri = getString(R.string.uri_android_developer)

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, uri)
        }

        startActivity(Intent.createChooser(intent, getString(R.string.share_title)))
    }

    private fun support() {

        val email = getString(R.string.email)
        val subject = getString(R.string.subject_email)
        val body = getString(R.string.body_email)


        val intent = Intent(Intent.ACTION_SENDTO).apply {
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

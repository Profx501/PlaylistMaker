package com.practicum.playlistmaker

import android.content.Context
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged

class SearchActivity : AppCompatActivity() {


    private var textValue: String = TEXT_DEF
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val inputEditText = findViewById<EditText>(R.id.search_edit_text)
        val clearButton = findViewById<ImageButton>(R.id.clear_button)
        val backButton = findViewById<ImageButton>(R.id.back_button)

        if (savedInstanceState != null) {
            textValue = savedInstanceState.getString(TEXT_SEARCH, TEXT_DEF)
            inputEditText.setText(textValue)
        }

        backButton.setOnClickListener {
            finish()
        }

        clearButton.setOnClickListener {
            inputEditText.setText("")
            val inputMethodManager =
                getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.hideSoftInputFromWindow(inputEditText.windowToken, 0)
        }

        inputEditText.doOnTextChanged { text, _, _, _ ->
            textValue = text?.toString() ?: TEXT_DEF
            clearButton.visibility = clearButtonVisibility(text)
        }
    }


    private fun clearButtonVisibility(s: CharSequence?) = if (s.isNullOrEmpty()) {
        View.GONE
    } else {
        View.VISIBLE
    }

    override fun onSaveInstanceState(
        outState: Bundle,
        outPersistentState: PersistableBundle
    ) {
        super.onSaveInstanceState(outState, outPersistentState)
        outState.putString(TEXT_SEARCH, textValue)
    }


    companion object {
        const val TEXT_SEARCH = "TEXT_SEARCH"
        const val TEXT_DEF = ""
    }
}
package com.wmpf.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL

class Level3Activity : AppCompatActivity() {
    private var targetWord = ""
    private var currentDisplay = ""
    private val guessedLetters = mutableSetOf<Char>()
    private val defaultWord = "ANDROID"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level3)

        val tvWordDisplay = findViewById<TextView>(R.id.tvWordDisplay)
        val etLetter = findViewById<EditText>(R.id.etLetter)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val btnNewWord = findViewById<Button>(R.id.btnNewWord)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnBack = findViewById<Button>(R.id.btnBack)

        loadNewWord(tvWordDisplay, btnGuess, tvStatus)

        btnGuess.setOnClickListener {
            val input = etLetter.text.toString().uppercase()
            if (input.isNotEmpty()) {
                val letter = input[0]
                guessedLetters.add(letter)
                if (targetWord.contains(letter)) {
                    tvStatus.text = "Correct!"
                } else {
                    tvStatus.text = "Wrong!"
                }
                updateDisplay(tvWordDisplay)
                etLetter.setText("")
                
                if (!currentDisplay.contains('_')) {
                    tvStatus.text = "Congratulations! You guessed: $targetWord"
                    btnGuess.isEnabled = false
                }
            }
        }

        btnNewWord.setOnClickListener {
            guessedLetters.clear()
            etLetter.setText("")
            loadNewWord(tvWordDisplay, btnGuess, tvStatus)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadNewWord(tvWordDisplay: TextView, btnGuess: Button, tvStatus: TextView) {
        guessedLetters.clear()
        btnGuess.isEnabled = false
        tvStatus.text = "Connecting to API..."
        tvWordDisplay.text = "..."
        
        lifecycleScope.launch {
            try {
                val word = fetchWordWithFallback()
                targetWord = word.uppercase()
                tvStatus.text = "Word loaded! Start guessing."
                btnGuess.isEnabled = true
                updateDisplay(tvWordDisplay)
            } catch (e: Exception) {
                tvStatus.text = "API unavailable. Using default word."
                targetWord = defaultWord
                btnGuess.isEnabled = true
                updateDisplay(tvWordDisplay)
            }
        }
    }

    private suspend fun fetchWordWithFallback(): String = withContext(Dispatchers.IO) {
        val endpoint = "https://random-words-api.kushcreates.com/api?language=en&words=1"
        val response = makeHttpRequest(endpoint)
        val parsed = parseWordResponse(response)
        if (parsed != null) {
            return@withContext parsed
        }
        throw Exception("No valid word received from API")
    }

    private fun parseWordResponse(response: String): String? {
        val trimmed = response.trim()
        if (!trimmed.startsWith("[")) return null

        val jsonArray = JSONArray(trimmed)
        if (jsonArray.length() == 0) return null

        val first = jsonArray.get(0)
        val rawWord = when (first) {
            is String -> first
            is JSONObject -> first.optString("word")
            else -> ""
        }

        val cleaned = rawWord.trim().lowercase()
        return if (cleaned.matches(Regex("^[a-z]{3,10}$"))) cleaned else null
    }

    private fun makeHttpRequest(urlString: String): String {
        val url = URL(urlString)
        val connection = url.openConnection() as HttpURLConnection
        try {
            connection.apply {
                connectTimeout = 5000
                readTimeout = 5000
                requestMethod = "GET"
            }
            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                return connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                throw Exception("HTTP ${connection.responseCode}")
            }
        } finally {
            connection.disconnect()
        }
    }

    private fun updateDisplay(textView: TextView) {
        val sb = StringBuilder()
        for (char in targetWord) {
            if (guessedLetters.contains(char)) {
                sb.append(char)
            } else {
                sb.append('_')
            }
        }
        currentDisplay = sb.toString()
        textView.text = currentDisplay.toList().joinToString(" ")
    }
}

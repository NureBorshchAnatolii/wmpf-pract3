package com.wmpf.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level4)

        val etRoman = findViewById<EditText>(R.id.etRoman)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvArabicResult = findViewById<TextView>(R.id.tvArabicResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnConvert.setOnClickListener {
            val roman = etRoman.text.toString().uppercase()
            try {
                val arabic = romanToArabic(roman)
                tvArabicResult.text = "Arabic: $arabic"
            } catch (e: Exception) {
                tvArabicResult.text = "Invalid Roman Numeral"
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun romanToArabic(roman: String): Int {
        val map = mapOf('I' to 1, 'V' to 5, 'X' to 10, 'L' to 50, 'C' to 100, 'D' to 500, 'M' to 1000)
        var result = 0
        var prevValue = 0
        for (i in roman.length - 1 downTo 0) {
            val currentValue = map[roman[i]] ?: throw IllegalArgumentException()
            if (currentValue < prevValue) {
                result -= currentValue
            } else {
                result += currentValue
            }
            prevValue = currentValue
        }
        return result
    }
}

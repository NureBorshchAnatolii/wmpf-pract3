package com.wmpf.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level1)

        val etNum1 = findViewById<EditText>(R.id.etNum1)
        val etNum2 = findViewById<EditText>(R.id.etNum2)
        val btnCount = findViewById<Button>(R.id.btnCount)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnCount.setOnClickListener {
            val n1 = etNum1.text.toString().toDoubleOrNull() ?: 0.0
            val n2 = etNum2.text.toString().toDoubleOrNull() ?: 0.0
            val sum = n1 + n2
            tvResult.text = "Sum: $sum"
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}

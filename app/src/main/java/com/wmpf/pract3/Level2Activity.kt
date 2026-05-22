package com.wmpf.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level2Activity : AppCompatActivity() {
    private val notes = mutableMapOf<String, String>()
    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level2)

        val calendarView = findViewById<CalendarView>(R.id.calendarView)
        val etNote = findViewById<EditText>(R.id.etNote)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val tvSavedNote = findViewById<TextView>(R.id.tvSavedNote)
        val btnBack = findViewById<Button>(R.id.btnBack)

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            selectedDate = "$dayOfMonth/${month + 1}/$year"
            tvSavedNote.text = notes[selectedDate] ?: "No notes for this date"
            etNote.setText(notes[selectedDate] ?: "")
        }

        btnSave.setOnClickListener {
            if (selectedDate.isNotEmpty()) {
                val note = etNote.text.toString()
                notes[selectedDate] = note
                tvSavedNote.text = note
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}

package com.example.lab3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_history)

        val tvContent = findViewById<TextView>(R.id.tv_history_content)
        val btnClear = findViewById<Button>(R.id.btn_clear)
        val btnBack = findViewById<Button>(R.id.btn_back)

        loadHistory(tvContent)

        btnClear.setOnClickListener {

            deleteFile("history_android.txt")
            tvContent.text = "Сховище порожнє"
            Toast.makeText(this, "Історію очищено", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener { finish() }
    }

    private fun loadHistory(textView: TextView) {
        try {

            val fis = openFileInput("history_android.txt")
            val isr = InputStreamReader(fis)
            val br = BufferedReader(isr)
            val sb = StringBuilder()
            var text: String? = br.readLine()
            while (text != null) {
                sb.append(text).append("\n")
                text = br.readLine()
            }
            if (sb.isEmpty()) textView.text = "Сховище порожнє"
            else textView.text = sb.toString()
        } catch (e: Exception) {
            textView.text = "Сховище порожнє"
        }
    }
}
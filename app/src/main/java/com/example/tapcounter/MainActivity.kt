package com.example.tapcounter

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnTap = findViewById<Button>(R.id.btnTap)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnTap.setOnClickListener {
            count++
            tvCount.text = count.toString()
        }

        btnReset.setOnClickListener {
            count = 0
            tvCount.text = count.toString()
        }
    }
}

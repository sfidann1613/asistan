package com.example.asistan

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "Merhaba, Samet Bey BALA hazır"
        text.textSize = 22f
        text.setPadding(48, 200, 48, 48)
        setContentView(text)
    }
}
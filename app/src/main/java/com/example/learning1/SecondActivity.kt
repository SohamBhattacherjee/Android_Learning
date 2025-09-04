package com.example.learning1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val btnIntent = findViewById<Button>(R.id.buttonBack)
        btnIntent.setOnClickListener{
            //Go to the previous activity
            intent = Intent(applicationContext, MainActivity::class.java)
            startActivity(intent)
        }

    }
}
package com.example.learning1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonDark = findViewById<Button>(R.id.btnDark)
        val buttonRead = findViewById<Button>(R.id.btnRead)
        val layout = findViewById<ConstraintLayout>(R.id.LinearLayout)
        val btnIntent = findViewById<Button>(R.id.buttonClick)

        buttonRead.setOnClickListener{
            //Change to Read Mode
            layout.setBackgroundResource(R.color.yellow)
        }
        buttonDark.setOnClickListener{
            //Change to Black Mode
            layout.setBackgroundResource(R.color.black)
        }
        btnIntent.setOnClickListener{
            intent = Intent(applicationContext,SecondActivity::class.java)
            startActivity(intent)
        }

    }
}
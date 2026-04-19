package com.example.mad2

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn1 = findViewById<Button>(R.id.btnClick)
        val btn2 = findViewById<Button>(R.id.btnLin)

        btn1.setOnClickListener {
            Toast.makeText(this, "Button 1 Clicked!", Toast.LENGTH_SHORT).show()
        }

        btn2.setOnClickListener {
            Toast.makeText(this, "Button 2 Clicked!", Toast.LENGTH_SHORT).show()
        }
    }
}
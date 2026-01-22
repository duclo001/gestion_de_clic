package com.example.my_projet

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.Button
import android.content.Intent
import androidx.core.content.ContextCompat

class MainActivity2 : AppCompatActivity() {
    private lateinit var view9: View
    private lateinit var button11: Button
    private lateinit var button12: Button

    // 0 = gris, 1 = blue, 2 = red
    private var colorState = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        view9 = findViewById<View>(R.id.view9)
        button11 = findViewById<Button>(R.id.button11)
        button12 = findViewById<Button>(R.id.button12)

        // Set initial color
        view9.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))

        button11.setOnClickListener {
            when (colorState) {
                0 -> {
                    // Change en bleu
                    view9.setBackgroundColor(ContextCompat.getColor(this, R.color.bleu))
                    colorState = 1
                }
                1 -> {
                    // Change to ruoge
                    view9.setBackgroundColor(ContextCompat.getColor(this, R.color.rouge))
                    colorState = 2
                }
                2 -> {
                    // Change back to gris
                    view9.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))
                    colorState = 0
                }
            }
        }

        button12.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}

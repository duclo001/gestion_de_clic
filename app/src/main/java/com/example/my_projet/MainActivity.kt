package com.example.my_projet

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    private lateinit var view5: View
    private lateinit var view6: View
    private lateinit var view7: View
    private lateinit var view8: View
    private lateinit var button5: Button
    private lateinit var button6: Button
    private lateinit var button7: Button
    private lateinit var button8: Button
    private lateinit var button10: Button
    private var isView5Blue = false
    private var isView6Blue = false
    private var isView7Blue = false
    private var isView8Blue = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        view5 = findViewById< View>(R.id.view5)
        view6 = findViewById< View>(R.id.view6)
        view7 = findViewById< View>(R.id.view7)
        view8= findViewById< View>(R.id.view8)


        button5 = findViewById<Button>(R.id.button5)
        button5.setOnClickListener {
            if (isView5Blue) {
                // Si c'est bleu, on remet en gris
                view5.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))
            } else {
                // Sinon, on met en bleu
                view5.setBackgroundColor(ContextCompat.getColor(this, R.color.bleu))
            }
            // On inverse l'état pour le prochain clic
            isView5Blue = !isView5Blue
        }

        button6 = findViewById<Button>(R.id.button6)
        button6.setOnClickListener {
            if (isView6Blue) {
                view6.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))
            } else {
                view6.setBackgroundColor(ContextCompat.getColor(this, R.color.bleu))
            }
            isView6Blue = !isView6Blue
        }

        button7 = findViewById<Button>(R.id.button7)
        button7.setOnClickListener {
            if (isView7Blue) {
                view7.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))
            } else {
                view7.setBackgroundColor(ContextCompat.getColor(this, R.color.bleu))
            }
            isView7Blue = !isView7Blue
        }

        button8 = findViewById<Button>(R.id.button8)
        button8.setOnClickListener {
            if (isView8Blue) {
                view8.setBackgroundColor(ContextCompat.getColor(this, R.color.gris))
            } else {
                view8.setBackgroundColor(ContextCompat.getColor(this, R.color.bleu))
            }
            isView8Blue = !isView8Blue
        }

        button10 = findViewById<Button>(R.id.button10)
        button10.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
}

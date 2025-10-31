package com.example.gra_w_kosci

import android.media.Image
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn = findViewById<Button>(R.id.button)
        val resetBtn = findViewById<Button>(R.id.resetButton)
        val wynLosTextview: TextView = findViewById(R.id.wynLosTextView)
        val wynGryTextView: TextView = findViewById(R.id.wynGryTextView)
        var diceScores = IntArray(5)
        var wynikLosowania: Int = 0
        var wynikGry: Int = 0

        val diceImageViews = arrayOf(
            findViewById<ImageView>(R.id.kosc1),
            findViewById<ImageView>(R.id.kosc2),
            findViewById<ImageView>(R.id.kosc3),
            findViewById<ImageView>(R.id.kosc4),
            findViewById<ImageView>(R.id.kosc5),

        )


        btn.setOnClickListener {
            wynikLosowania = 0

            rollDice(diceImageViews, diceScores)

            for(i in 1..6){
                var numCounter = 0
                for(j in diceScores.indices){
                    if(diceScores[j] == i) numCounter++
                }

                if(numCounter >= 2) wynikLosowania += i * numCounter
            }

            wynikGry += wynikLosowania
            wynLosTextview.text = "Wynik tego losowania: $wynikLosowania"
            wynGryTextView.text = "Wynik gry: $wynikGry"
        }

        resetBtn.setOnClickListener {
            wynikGry = 0
            wynGryTextView.text = "Wynik gry: $wynikGry"
        }
    }

    fun rollDice(kosc: Array<ImageView>, diceScores: IntArray){
        for(i in diceScores.indices){
            diceScores[i] = (1..6).random()
        }
        setViews(kosc, diceScores)
    }

    fun setViews(kosc: Array<ImageView>, diceScores: IntArray){
        for(i in diceScores.indices){
            when(diceScores[i]){
                1 -> kosc[i].setImageResource(R.drawable.k1)
                2 -> kosc[i].setImageResource(R.drawable.k2)
                3 -> kosc[i].setImageResource(R.drawable.k3)
                4 -> kosc[i].setImageResource(R.drawable.k4)
                5 -> kosc[i].setImageResource(R.drawable.k5)
                6 -> kosc[i].setImageResource(R.drawable.k6)
                else -> kosc[i].setImageResource(R.drawable.question)
            }
        }
    }
}


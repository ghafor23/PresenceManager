package com.fixly.presencemanager // <-- GARDER VOTRE LIGNE package EXISTANTE

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class StatistiquesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statistiques)

        val vue = findViewById<ProgressionView>(R.id.progressionView)
        var valeur = 75

        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            valeur = (valeur + 10).coerceAtMost(100)
            vue.setProgressionValeur(valeur)
        }
        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            valeur = (valeur - 10).coerceAtLeast(0)
            vue.setProgressionValeur(valeur)
        }
    }
}
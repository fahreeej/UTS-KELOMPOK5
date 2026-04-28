package com.project.restoku

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import androidx.cardview.widget.CardView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?)  {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val username = intent.getStringExtra("USERNAME")

        val textWelcome = findViewById<TextView>(R.id.textWelcome)
        textWelcome.text = "Hello, $username"

        val cardMenu = findViewById<CardView>(R.id.cardMenu)
        cardMenu.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }

        val cardHistory = findViewById<CardView>(R.id.cardHistory)
        cardHistory.setOnClickListener {
            startActivity(Intent(this, MainActivity3::class.java))
        }

        val cardLocation = findViewById<CardView>(R.id.cardLocation)
        cardLocation.setOnClickListener {
            startActivity(Intent(this, MainActivity4::class.java))
        }

        val cardContact = findViewById<CardView>(R.id.cardContact)
        cardContact.setOnClickListener {
            startActivity(Intent(this, MainActivity5::class.java))
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
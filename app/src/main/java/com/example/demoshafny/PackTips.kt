package com.example.demoshafny

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PackTips : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pack_tips)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<android.widget.ImageView>(R.id.home).setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.ImageView>(R.id.goals).setOnClickListener {
            val intent = Intent(this, Goals::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.ImageView>(R.id.chats).setOnClickListener {
            val intent = Intent(this, Chats::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.ImageView>(R.id.profile).setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.ImageView>(R.id.back).setOnClickListener {
            val intent = Intent(this, Tips::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.ImageView>(R.id.esTip1).setOnClickListener {
            val intent = Intent(this, EssentailTips::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.TextView>(R.id.esTip2).setOnClickListener {
            val intent = Intent(this, EssentailTips::class.java)
            startActivity(intent)
        }
    }
}
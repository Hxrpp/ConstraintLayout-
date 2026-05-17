package com.example.atividades

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBlogPost = findViewById<Button>(R.id.btnBlogPost)
        val btnSerie = findViewById<Button>(R.id.btnSerie)
        val btnConcurso = findViewById<Button>(R.id.btnConcurso)

        btnBlogPost.setOnClickListener {
            val intent = Intent(this, BlogPostActivity::class.java)
            startActivity(intent)
        }

        btnSerie.setOnClickListener {
            val intent = Intent(this, SerieActivity::class.java)
            startActivity(intent)
        }

        btnConcurso.setOnClickListener {
            val intent = Intent(this, ConcursoTextosActivity::class.java)
            startActivity(intent)
        }
    }
}

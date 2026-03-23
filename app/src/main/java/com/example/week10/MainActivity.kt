package com.example.week10

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.week10.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        val movies = JSONUtility.loadMovies(this)

        if (movies.isEmpty()) {
            Toast.makeText(this, "No movies loaded", Toast.LENGTH_LONG).show()
        }

        binding.recyclerView.adapter = MovieAdapter(movies)
    }
}
package com.example.week10

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.week10.databinding.MovieItemBinding

class MovieAdapter(private val movies: List<Movie>) :
    RecyclerView.Adapter<MovieAdapter.ViewHolder>() {

    class ViewHolder(val binding: MovieItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = MovieItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movie = movies[position]

        holder.binding.title.text = movie.title
        holder.binding.year.text =
            if (movie.year == 0) "Year: Unknown" else "Year: ${movie.year}"
        holder.binding.genre.text = "Genre: ${movie.genre}"
        holder.binding.poster.setImageResource(movie.posterResId)
    }

    override fun getItemCount(): Int = movies.size
}
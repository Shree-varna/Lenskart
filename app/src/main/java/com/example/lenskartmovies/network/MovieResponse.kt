package network

import com.example.lenskartmovies.model.Movie

data class MovieResponse(
    val results: List<Movie>
)

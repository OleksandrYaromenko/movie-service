package org.example.service;

import org.example.model.Movie;
import org.example.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie save(Movie movie) {
        return movieRepository.save(movie);
    }

    public List<Movie> getAll() {
        return movieRepository.findAll();
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
    }
    public String watchMovie(Long id, boolean premiumUser) {
        Movie movie = getById(id);

        if (movie.isPremiumOnly() && !premiumUser) {
            throw new RuntimeException("This movie is available only for premium users");
        }

        return "You can watch movie: " + movie.getTitle();
    }

    public void delete(Long id) {
        movieRepository.deleteById(id);
    }
    public List<Movie> saveAll(List<Movie> movies) {
        return movieRepository.saveAll(movies);
    }
}
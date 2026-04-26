package org.example.controller;

import org.example.model.Movie;
import org.example.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAll();
    }

    @PostMapping
    public Movie save(@RequestBody Movie movie) {
        return movieService.save(movie);
    }
    @GetMapping("/{id}")
    public Movie getById(@PathVariable Long id) {
        return movieService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        movieService.delete(id);
    }
    @PostMapping("/bulk")
    public List<Movie> saveAll(@RequestBody List<Movie> movies) {
        return movieService.saveAll(movies);
    }
    @GetMapping("/{id}/watch")
    public String watchMovie(@PathVariable Long id,
                             @RequestParam(defaultValue = "false") boolean premium) {
        return movieService.watchMovie(id, premium);
    }
}
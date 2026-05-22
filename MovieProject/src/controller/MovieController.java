package controller;

import dao.MovieDAO;
import model.Movie;

import java.util.List;

public class MovieController {

    MovieDAO dao = new MovieDAO();

    public void tambahMovie(String judul, float alur, float penokohan, float akting) {

        Movie movie = new Movie(judul, alur, penokohan, akting);

        dao.insert(movie);
    }

    public List<Movie> tampilMovie() {
        return dao.getAllMovie();
    }

    public void updateMovie(int id, String judul, float alur, float penokohan, float akting) {

        Movie movie = new Movie(judul, alur, penokohan, akting);

        movie.setId(id);

        dao.update(movie);
    }

    public void deleteMovie(int id) {
        dao.delete(id);
    }
}
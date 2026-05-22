package dao;
import config.ConnectionDB;
import model.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO extends ConnectionDB {

    Connection conn;

    public MovieDAO() {
        conn = getConnection();
    }

    public void insert(Movie movie) {

        String query = "INSERT INTO movie(judul, alur, penokohan, akting, rating) VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement statement = conn.prepareStatement(query);

            statement.setString(1, movie.getJudul());
            statement.setFloat(2, movie.getAlur());
            statement.setFloat(3, movie.getPenokohan());
            statement.setFloat(4, movie.getAkting());
            statement.setFloat(5, movie.getRating());

            statement.executeUpdate();

            System.out.println("Data berhasil ditambah");

        } catch (SQLException e) {
            System.out.println("Insert gagal : " + e.getMessage());
        }
    }

    public List<Movie> getAllMovie() {

        List<Movie> listMovie = new ArrayList<>();

        String query = "SELECT * FROM movie";

        try {

            Statement statement = conn.createStatement();

            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                Movie movie = new Movie();

                movie.setId(resultSet.getInt("id"));
                movie.setJudul(resultSet.getString("judul"));
                movie.setAlur(resultSet.getFloat("alur"));
                movie.setPenokohan(resultSet.getFloat("penokohan"));
                movie.setAkting(resultSet.getFloat("akting"));
                movie.setRating(resultSet.getFloat("rating"));

                listMovie.add(movie);
            }

        } catch (SQLException e) {
            System.out.println("Read gagal : " + e.getMessage());
        }

        return listMovie;
    }

    public void update(Movie movie) {

        String query = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, rating=? WHERE id=?";

        try {

            PreparedStatement statement = conn.prepareStatement(query);

            statement.setString(1, movie.getJudul());
            statement.setFloat(2, movie.getAlur());
            statement.setFloat(3, movie.getPenokohan());
            statement.setFloat(4, movie.getAkting());
            statement.setFloat(5, movie.getRating());
            statement.setInt(6, movie.getId());

            statement.executeUpdate();

            System.out.println("Data berhasil diupdate");

        } catch (SQLException e) {
            System.out.println("Update gagal : " + e.getMessage());
        }
    }

    public void delete(int id) {

        String query = "DELETE FROM movie WHERE id=?";

        try {

            PreparedStatement statement = conn.prepareStatement(query);

            statement.setInt(1, id);

            statement.executeUpdate();

            System.out.println("Data berhasil dihapus");

        } catch (SQLException e) {
            System.out.println("Delete gagal : " + e.getMessage());
        }
    }
}
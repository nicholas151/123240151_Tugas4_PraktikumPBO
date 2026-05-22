package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    protected Connection connection;

    public Connection getConnection() {

        try {
            String url = "jdbc:mysql://localhost:3306/movie_db";
            String user = "root";
            String pass = "";

            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

            connection = DriverManager.getConnection(url, user, pass);

            System.out.println("Koneksi Berhasil");

        } catch (SQLException e) {
            System.out.println("Koneksi Gagal : " + e.getMessage());
        }

        return connection;
    }
}


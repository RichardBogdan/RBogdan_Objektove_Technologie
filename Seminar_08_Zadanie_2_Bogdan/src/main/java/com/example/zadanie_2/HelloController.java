package com.example.zadanie_2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloController {
    //SQL
    private final String URL = "jdbc:mysql://localhost/movies";
    private final String USERNAME = "root";
    private final String PASSWORD = "";
    private Connection conn;

    //FXML
    @FXML private Label lbl;
    @FXML private TableView<Movie> t1;   // t1 == filmy
    @FXML private TableView<Genre> t2;   // t2 == žánre vybraného filmu
    @FXML private TableColumn<Movie, String> t1Title, t1Link;
    @FXML private TableColumn<Movie, Number> t1Length, t1Year;
    @FXML private TableColumn<Genre, String> t2Genre;

    //OSTATNE
    ObservableList<Movie> movies = FXCollections.observableArrayList();
    ObservableList<Genre> genres = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // t1: filmy
        t1.setItems(movies);
        t1Title.setCellValueFactory(c -> c.getValue().getTitle());
        t1Length.setCellValueFactory(c -> c.getValue().getLength());
        t1Year.setCellValueFactory(c -> c.getValue().getYear());
        t1Link.setCellValueFactory(c -> c.getValue().getLink());

        // t2: žánre
        t2.setItems(genres);
        t2Genre.setCellValueFactory(c -> c.getValue().getName());

        lbl.setText("Vyber film");

        // po kliknutí na film načítaj jeho žánre
        t1.getSelectionModel().selectedItemProperty().addListener((obs, oldMovie, newMovie) -> {
            if (newMovie != null) {
                loadGenres(newMovie);
            }
        });


        try {
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Vsetko OK");
            loadMovies();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // t1: všetky filmy
    private void loadMovies() {
        movies.clear();
        String sql = "SELECT id, title, length, year, link FROM movie";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                movies.add(new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getInt("length"),
                        rs.getInt("year"),
                        rs.getString("link")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // t2: žánre vybraného filmu + label s počtom žánrov
    private void loadGenres(Movie movie) {
        genres.clear();

        String sql = "SELECT g.id, g.name " +
                "FROM movie_genres mg " +
                "JOIN genre g ON mg.genre_id = g.id " +
                "WHERE mg.movie_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movie.getId().get());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    genres.add(new Genre(rs.getInt("id"), rs.getString("name")));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        lbl.setText("Movie " + movie.getTitle().get() + " in " + genres.size() + " genres");
    }
}
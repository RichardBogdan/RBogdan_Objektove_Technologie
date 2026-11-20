package com.example.seminar_8;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloController {
    //SQL
    private final String URL = "jdbc:mysql://localhost/javafx";
    private final String USERNAME = "root";
    private final String PASSWORD = "";
    private Connection conn;

    //FXML
    @FXML private TableView<Invoice> t1, t2; //
    @FXML private TableColumn<Invoice, Number> t1idCol, t2priceCol, t2quantityCol;
    @FXML private TableColumn<Invoice, String> t1dateCol, t1statusCol, t2nameCol, t2categoryCol;
    @FXML private Pane paneBottom;
    @FXML private BorderPane root;
    @FXML private Label invoiceTotal;

    //OSTATNE
    public ObservableList<Invoice> invoiceData = FXCollections.observableArrayList();
    public ObservableList<Invoice> itemData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        //t1
        t1.setItems(invoiceData);
        t1idCol.setCellValueFactory(c -> c.getValue().getIdProperty());
        t1dateCol.setCellValueFactory(c -> c.getValue().getDateProperty());
        t1statusCol.setCellValueFactory(c -> c.getValue().getStatusProperty());

        //t2
        t2.setItems(itemData);
        t2nameCol.setCellValueFactory(c -> c.getValue().getNameProperty());
        t2categoryCol.setCellValueFactory(c -> c.getValue().getCategoryProperty());
        t2priceCol.setCellValueFactory(c -> c.getValue().getPriceProperty());
        t2quantityCol.setCellValueFactory(c -> c.getValue().getQuantityProperty());

        invoiceTotal.setText("Celkom: 0.00 €");


        t1.getSelectionModel().selectedItemProperty().addListener((obs, oldInv, newInv) -> {
            if (newInv != null) {
                loadItems(newInv.getIdProperty().get());
            }
        });


        try {
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Pripojené k databáze");
            loadInvoices();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private void loadInvoices() {
        invoiceData.clear();
        String sql = "SELECT id, date, status FROM invoice";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                invoiceData.add(new Invoice(
                        rs.getInt("id"),
                        rs.getString("date"),
                        rs.getString("status"),
                        0.0, 0, "", ""
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadItems(int invoiceId) {
        itemData.clear();
        double total = 0;

        String sql = "SELECT p.name, c.name AS category, p.price, ii.amount " +
                "FROM invoice_items ii " +
                "JOIN product p ON ii.id_product = p.id " +
                "JOIN category c ON p.category_id = c.id " +
                "WHERE ii.id_invoice = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, invoiceId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("name");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int amount = rs.getInt("amount");

                    itemData.add(new Invoice(invoiceId, "", "", price, amount, name, category));
                    total += price * amount;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        invoiceTotal.setText(String.format("Celkom: %.2f €", total));
    }
}
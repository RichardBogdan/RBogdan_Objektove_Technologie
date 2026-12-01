package com.example.seminar_09_2;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.Optional;

public class HelloController {
    // SQL pripojenie (prispôsobte si názov databázy, napr. javafx8a)
    private final String URL = "jdbc:mysql://localhost:3306/javafx8";
    private final String USRNM = "root";
    private final String PSWD = "";

    // FXML väzby podľa vášho nového FXML súboru
    @FXML private TableView<Expense> tView;
    @FXML private TableColumn<Expense, Integer> idCol;
    @FXML private TableColumn<Expense, Double> priceCol;
    @FXML private TableColumn<Expense, LocalDate> dateCol;
    @FXML private TableColumn<Expense, String> shopCol;
    @FXML private TableColumn<Expense, String> categoryCol;

    @FXML private TextField search;
    @FXML private TextField price;
    @FXML private DatePicker date;
    @FXML private ComboBox<Shop> shopCb;
    @FXML private ComboBox<Category> categoryCb;

    // Ostatné premenné pre dáta a stav
    private final ObservableList<Expense> expenses = FXCollections.observableArrayList();
    private final ObservableList<Shop> shops = FXCollections.observableArrayList();
    private final ObservableList<Category> categories = FXCollections.observableArrayList();
    private Integer currentID = null;

    @FXML
    private void initialize() {
        // Prepojenie stĺpcov tabuľky s vlastnosťami triedy Expense
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        shopCol.setCellValueFactory(c -> new SimpleStringProperty(
                Optional.ofNullable(c.getValue().getShop()).map(Shop::getName).orElse("-")));

        categoryCol.setCellValueFactory(c -> new SimpleStringProperty(
                Optional.ofNullable(c.getValue().getCategory()).map(Category::getName).orElse("-")));

        // Naplnenie ComboBoxov
        shopCb.setItems(shops);
        categoryCb.setItems(categories);

        // Nastavenie dát do tabuľky
        tView.setItems(expenses);

        // Načítanie dát z databázy
        refreshShops();
        refreshCategories();
        refreshExpenses();

        // Listener na výber záznamu v tabuľke (editácia)
        tView.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) { clearForm(); return; }
            bindToForm(newV);
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USRNM, PSWD);
    }

    private void refreshShops() {
        shops.clear();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id, name FROM shop ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                shops.add(new Shop(rs.getInt("id"), rs.getString("name")));
            }
        } catch (SQLException e) {
            error("DB error", e);
        }
    }

    private void refreshCategories() {
        categories.clear();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id, name FROM category ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categories.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (SQLException e) {
            error("DB error", e);
        }
    }

    private Expense mapExpense(ResultSet rs) throws SQLException {
        Expense e = new Expense();
        e.setId(rs.getInt("id"));
        e.setPrice(rs.getDouble("price"));
        e.setDate(rs.getDate("date").toLocalDate());

        int shopId = rs.getInt("shop_id");
        if (!rs.wasNull()) {
            e.setShop(new Shop(shopId, rs.getString("shop_name")));
        }

        int catId = rs.getInt("category_id");
        if (!rs.wasNull()) {
            e.setCategory(new Category(catId, rs.getString("cat_name")));
        }
        return e;
    }

    private ObservableList<Expense> findAllExpenses() {
        ObservableList<Expense> list = FXCollections.observableArrayList();
        String sql = "SELECT e.id, e.price, e.date, e.shop_id, e.category_id, " +
                "s.name AS shop_name, c.name AS cat_name " +
                "FROM expense e " +
                "JOIN shop s ON s.id = e.shop_id " +
                "JOIN category c ON c.id = e.category_id ORDER BY e.id";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapExpense(rs));
            }
        } catch (SQLException e) {
            error("DB error", e);
        }
        return list;
    }

    private void refreshExpenses() {
        expenses.setAll(findAllExpenses());
    }

    private int insertExpense(Expense e) throws SQLException {
        String sql = "INSERT INTO expense(price, date, shop_id, category_id) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, e.getPrice());
            ps.setDate(2, Date.valueOf(e.getDate()));

            if (e.getShop() == null) ps.setNull(3, Types.INTEGER);
            else ps.setInt(3, e.getShop().getId());

            if (e.getCategory() == null) ps.setNull(4, Types.INTEGER);
            else ps.setInt(4, e.getCategory().getId());

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Insert failed: no generated key");
    }

    private void updateExpense(Expense e) throws SQLException {
        String sql = "UPDATE expense SET price=?, date=?, shop_id=?, category_id=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, e.getPrice());
            ps.setDate(2, Date.valueOf(e.getDate()));

            if (e.getShop() == null) ps.setNull(3, Types.INTEGER);
            else ps.setInt(3, e.getShop().getId());

            if (e.getCategory() == null) ps.setNull(4, Types.INTEGER);
            else ps.setInt(4, e.getCategory().getId());

            ps.setInt(5, e.getId());
            ps.executeUpdate();
        }
    }

    private void deleteExpense(int id) throws SQLException {
        String sql = "DELETE FROM expense WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private void clearForm() {
        currentID = null;
        price.clear();
        date.setValue(LocalDate.now());
        shopCb.getSelectionModel().clearSelection();
        categoryCb.getSelectionModel().clearSelection();
    }

    private Expense readFromForm() {
        Expense e = new Expense();
        e.setPrice(Double.parseDouble(price.getText().trim()));
        e.setDate(date.getValue());
        e.setShop(shopCb.getSelectionModel().getSelectedItem());
        e.setCategory(categoryCb.getSelectionModel().getSelectedItem());
        return e;
    }

    private void bindToForm(Expense e) {
        currentID = e.getId();
        price.setText(Double.toString(e.getPrice()));
        date.setValue(e.getDate());

        shopCb.getSelectionModel().select(
                shops.stream().filter(s -> e.getShop() != null && s.getId() == e.getShop().getId()).findFirst().orElse(null)
        );
        categoryCb.getSelectionModel().select(
                categories.stream().filter(c -> e.getCategory() != null && c.getId() == e.getCategory().getId()).findFirst().orElse(null)
        );
    }

    @FXML
    private void add() {
        tView.getSelectionModel().clearSelection();
        clearForm();
    }

    @FXML
    private void rem() {
        Expense selected = tView.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Naozaj chcete zmazať tento výdaj?", ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle("Potvrdenie zmazania");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                deleteExpense(selected.getId());
                refreshExpenses();
                clearForm();
            } catch (SQLException e) {
                error("DB error", e);
            }
        }
    }

    @FXML
    private void save() {
        try {
            if (price.getText().isEmpty() || date.getValue() == null || shopCb.getValue() == null || categoryCb.getValue() == null) {
                warn("Chyba", "Vyplňte všetky povinné polia!");
                return;
            }

            Expense e = readFromForm();
            if (currentID == null) {
                insertExpense(e);
                info("Úspech", "Výdaj bol úspešne pridaný.");
            } else {
                e.setId(currentID);
                updateExpense(e);
                info("Úspech", "Výdaj bol úspešne aktualizovaný.");
            }
            refreshExpenses();
            clearForm();
            tView.getSelectionModel().clearSelection();
        } catch (NumberFormatException e) {
            error("Chyba formátu", new IllegalArgumentException("Zadajte platnú číselnú hodnotu pre cenu."));
        } catch (SQLException e) {
            error("DB error", e);
        }
    }

    @FXML
    private void onSearch() {
        String q = search.getText() == null ? "" : search.getText().trim();
        if (q.isEmpty()) {
            refreshExpenses();
            return;
        }

        ObservableList<Expense> list = FXCollections.observableArrayList();
        String sql = "SELECT e.id, e.price, e.date, e.shop_id, e.category_id, " +
                "s.name AS shop_name, c.name AS cat_name " +
                "FROM expense e " +
                "JOIN shop s ON s.id = e.shop_id " +
                "JOIN category c ON c.id = e.category_id " +
                "WHERE c.name LIKE CONCAT('%',?, '%') OR s.name LIKE CONCAT('%', ?, '%')";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, q);
            ps.setString(2, q);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapExpense(rs));
                }
            }
            expenses.setAll(list);
        } catch (SQLException e) {
            error("DB error", e);
        }
    }

    private void info(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }

    private void warn(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }

    private void error(String title, Throwable t) {
        String msg = t.getMessage() == null ? t.toString() : t.getMessage();
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }
}

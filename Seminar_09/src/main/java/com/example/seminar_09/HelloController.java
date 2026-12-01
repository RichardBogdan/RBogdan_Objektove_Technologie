package com.example.seminar_09;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;
import java.util.Optional;


public class HelloController {
    //SQL
    private final String URL = "jdbc:mysql://localhost/javafx";
    private final String USRNM = "root";
    private final String PSWD = "";
    private Connection con;
    //FXML
    @FXML private TableView<Product> table;
    @FXML private TableColumn<Product,String> name, category;
    @FXML private TableColumn<Product,Number> price, quantity;
    @FXML private TextField tf1,tf2,tf3;
    @FXML private Spinner<Integer> spinner;
    @FXML private ComboBox<Category> combobox;
    @FXML private Label lbl;

    //OSTATNE
    ObservableList<Product> products = FXCollections.observableArrayList();
    ObservableList<Category> categories = FXCollections.observableArrayList();
    private Integer currentID = null;

    @FXML // ZMENA: pridane @FXML, inak sa initialize() nikdy nezavola
    private void initialize(){
        lbl.setText("Status");

        name.setCellValueFactory(c -> c.getValue().nameProperty());
        price.setCellValueFactory(c -> c.getValue().priceProperty());
        quantity.setCellValueFactory(c -> c.getValue().quantityProperty());
        category.setCellValueFactory(c -> new SimpleStringProperty(     //somethging something ze to je category
                Optional.ofNullable(c.getValue().getCategory()).map(Category::getName).orElse("-")));

        spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 1));
        combobox.setItems(categories);

        table.setItems(products);
        refreshCategories();
        refreshProducts();

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if(newV == null) { clearForm(); return; }
            bindToForm(newV);
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USRNM, PSWD);
    }

    private void refreshCategories() {
        categories.clear();
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT id, name FROM category ORDER BY name");
            ResultSet rs = ps.executeQuery();
            while(rs.next()) categories.add(new Category(rs.getInt("id"),rs.getString("name")));

            con.close();
        } catch(SQLException e) {
            error("DB error", e);
        }
    }

    // ZMENA: pridana chybajuca metoda mapProduct
    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getDouble("price"));
        p.setQuantity(rs.getInt("quantity"));
        int cid = rs.getInt("cid");
        if(!rs.wasNull()) p.setCategory(new Category(cid, rs.getString("cname")));
        return p;
    }

    private ObservableList<Product> findAllProducts() {
        ObservableList<Product> list = FXCollections.observableArrayList();
        String sql = "SELECT p.id, p.name, p.price, p.quantity, c.id AS cid, c.name AS cname "+
                "FROM product p LEFT JOIN category c ON c.id = p.category_id ORDER BY p.id";
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) list.add(mapProduct(rs));

            con.close();
        }
        catch(SQLException e) {
            System.out.println(e.getMessage());
            error("DB error", e);
        }
        return list;
    }

    private void refreshProducts() {
        products.setAll(findAllProducts());
        status("Rows: "+products.size());
    }
    private int insertProduct(Product p) throws SQLException {
        String sql = "INSERT INTO product(name, price, quantity, category_id) VALUES (?, ?, ?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getQuantity());
        if(p.getCategory() == null) ps.setNull(4, Types.INTEGER);
        else ps.setInt(4, p.getCategory().getId());
        ps.executeUpdate();
        ResultSet keys = ps.getGeneratedKeys();
        if(keys.next()) {
            int id = keys.getInt(1);
            p.setId(id);
            con.close(); // ZMENA: zatvorenie spojenia
            return id;
        }
        con.close(); // ZMENA: zatvorenie spojenia
        throw new SQLException("Insert failed: no generated key");
    }
    private void updateProduct(Product p) throws SQLException {
        String sql = "UPDATE product SET name=?, price=?, quantity=?, category_id=? WHERE id=?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getQuantity());
        if(p.getCategory() == null) ps.setNull(4, Types.INTEGER);
        else ps.setInt(4, p.getCategory().getId());
        ps.setInt(5, p.getId());
        ps.executeUpdate();

        con.close();
    }
    private void deleteProduct(int id) throws SQLException {
        String sql = "DELETE FROM product WHERE id=?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    private record Validation(boolean ok, String msg) {}
    private Validation validateForm() {
        // ZMENA: nameField/priceField/quantityField -> tf1/tf2/spinner
        if(tf1.getText() == null || tf1.getText().isEmpty())
            return new Validation(false, "Name is required");
        if(!isValidDouble(tf2.getText()) || Double.parseDouble(tf2.getText().trim()) < 0)
            return new Validation(false, "Invalid price");
        if(!isValidInt(spinner.getValue().toString()) || spinner.getValue() < 0)
            return new Validation(false, "Invalid quantity");
        return new Validation(true, "OK");
    }

    private boolean isValidDouble(String s) {
        try {
            Double.parseDouble(s.trim());
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    private boolean isValidInt(String s) {
        try {
            Integer.parseInt(s.trim());
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    private void status(String msg) {
        if(lbl!=null) lbl.setText(msg);
    }

    private void info(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }

    private void warn(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }

    private boolean confirm(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.OK, ButtonType.CANCEL);
        a.setHeaderText(null); a.setTitle(title);
        return a.showAndWait().filter(bt -> bt == ButtonType.OK).isPresent();
    }

    private void error(String title, Throwable t) {
        String mgs = t.getMessage() == null ? t.toString() : t.getMessage();
        Alert a = new Alert(Alert.AlertType.ERROR, mgs, ButtonType.OK);
        a.setHeaderText(null); a.setTitle(title); a.showAndWait();
    }

    private void clearForm() {
        currentID = null;
        tf1.clear();
        tf2.clear();
        spinner.getValueFactory().setValue(1); // ZMENA: namiesto getEditor().clear()
        combobox.getSelectionModel().clearSelection();
        status("");}

    private Product readFromForm() {
        Product p = new Product();
        p.setName(tf1.getText().trim());
        p.setPrice(Double.parseDouble(tf2.getText().trim()));
        p.setQuantity(spinner.getValue());
        p.setCategory(combobox.getSelectionModel().getSelectedItem());
        return p;
    }

    private void bindToForm(Product p) {
        currentID = p.getId();
        tf1.setText(p.getName());
        tf2.setText(Double.toString(p.getPrice()));
        spinner.getValueFactory().setValue(p.getQuantity()); // ZMENA: namiesto getEditor().setText(...)
        if(p.getCategory() == null) combobox.getSelectionModel().clearSelection();
        else {
            for(Category c: categories) {
                if(c.getId() == p.getCategory().getId()) {
                    combobox.getSelectionModel().select(c);
                    break;
                }
            }
        }
        status("Editing id="+currentID);
    }
    private ObservableList<Product> searchProducts(String query) throws SQLException {
        ObservableList<Product> list = FXCollections.observableArrayList();
        String sql = "Select p.id, p.name, p.price, p.quantity, c.id AS cid, c.name AS cname "+
                "FROM product p LEFT JOIN category c on c.id = p.category_id "+
                "WHERE p.name LIKE CONCAT('%',?,'%') ORDER BY p.id";
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) list.add(mapProduct(rs));
            con.close(); // ZMENA: zatvorenie spojenia
        } catch(SQLException e) {
            throw new SQLException("Search failed: "+e.getMessage());
        }
        return list;
    }



    @FXML private void addNew(){
        table.getSelectionModel().clearSelection();
        clearForm();
        status("New product");
    }
    @FXML private void del(){

        Product p = table.getSelectionModel().getSelectedItem();
        if(p == null) return;
        if(!confirm("Delete", "Delete product: "+p.getName()+"?")) return;
        try {
            deleteProduct(p.getId());
            refreshProducts();
            clearForm();
            table.getSelectionModel().clearSelection();
        } catch(SQLException e) {
            error("DB error", e);
        }

    }

    @FXML private void save(){
        {
            Validation v = validateForm();
            if(!v.ok) { warn("Validation", v.msg); return; }
            Product p = readFromForm();
            try {
                if(currentID == null) {
                    int id = insertProduct(p);
                    info("Saved", "Product created (id="+id+")");
                }
                else {
                    p.setId(currentID);
                    updateProduct(p);
                    info("Saved", "Product (id="+currentID+") updated");
                }        refreshProducts();
                clearForm();
                table.getSelectionModel().clearSelection();
            } catch (SQLException e) {
                error("DB error", e);
            }
        }

    }
    @FXML private void refresh(){
        refreshProducts();
    }
    @FXML private void onSearch() {
        String q = tf3.getText() == null ? "" : tf3.getText().trim();
        if(q.isEmpty()) { refreshProducts(); return;}
        try {
            products.setAll(searchProducts(q));
            status("Search: \""+q+"\" - "+products.size() + " rows");
        } catch(SQLException e) {
            error("DB error", e);
        }
    }

}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author RCS
 */
public class ProductManagementController {
    // making the object for the db connection
    private Connection connectionObject;
    
    // constructor to link the db
    public ProductManagementController(){
        try {
            String url = "jdbc:mysql://localhost:3306/SweTechMart";
            String user = "root";
            String password = ""; // null since there is no password in my SQL workbench
            connectionObject = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // function to add a new product
    public void addProduct(Product product) {
        String query = "INSERT INTO products (name, description, price, stock, category) VALUES (?, ?, ?, ?, ?)";
    
        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            // Set the values to the prepared statement
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getStock());
            stmt.setString(5, product.getCategory());

            // Execute the query to insert the product into the database
            stmt.executeUpdate();
        } catch (SQLException e) {
            // Print the error if an exception occurs
            System.err.println("Error while adding a product: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // function to update products
    public boolean editProduct(Product product) {
        String query = "UPDATE products SET name = ?, description = ?, price = ?,"
                     + " stock = ?, category = ? WHERE id = ?";
        boolean isUpdated = false;

        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            // Setting the values
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getStock());
            stmt.setString(5, product.getCategory());
            stmt.setInt(6, product.getId());

            // Executing the update
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                isUpdated = true; // Update was successful
            }
        } catch (SQLException e) {
            System.err.println("Error updating product: " + e.getMessage());
            // Optionally log the error using a logger
        }
        return isUpdated;
    }

    
    // function to remove products
    public void removeProduct(int productId){
        String query = "DELETE FROM products where id = ?";
        // removing the products using their id
        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            stmt.setInt(1, productId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // function to view all products
    public ResultSet getAllProducts(){
        String query = "SELECT id, name, description, price, stock, category FROM products";
        try{
            PreparedStatement stmt = connectionObject.prepareStatement(query);
            return stmt.executeQuery();
        }catch(SQLException ex){
            ex.printStackTrace();
            return null;
        }
    }
    
}

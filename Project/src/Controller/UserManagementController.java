/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

/**
 *
 * @author RCS
 */
public class UserManagementController {
    
    // making the object for the db connection
    private Connection connectionObject;
    
    // constructor to link the db
    public UserManagementController(){
        try {
            String url = "jdbc:mysql://localhost:3306/SweTechMart";
            String user = "root";
            String password = ""; // null since there is no password in my SQL workbench
            connectionObject = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //function to add a new user
    public void addUser(User user){
        String query = "INSERT INTO users (name, password, email, role) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getPassword());  // Ensure you hash the password before saving
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getRole());  // Example roles: "admin", "customer", etc.

            stmt.executeUpdate();
            System.out.println("User added successfully!");
        } catch (SQLException e) {
            System.err.println("Error adding user: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // function to edit an exisiting user
    public boolean editUser(User user) {
        String query = "UPDATE users SET name = ?, password = ?, email = ?, role = ? WHERE id = ?";
        boolean isUpdated = false;

        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getPassword());  // Ensure you hash the password before updating
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getRole());
            stmt.setInt(5, user.getId());  // ID of the user to edit

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                isUpdated = true;  // User was updated successfully
            }
        } catch (SQLException e) {
            System.err.println("Error updating user: " + e.getMessage());
            e.printStackTrace();
        }
        return isUpdated;
    }
    
    // function to remove an existing user
    public boolean removeUser(int userId) {
        String query = "DELETE FROM users WHERE id = ?";
        boolean isDeleted = false;

        try (PreparedStatement stmt = connectionObject.prepareStatement(query)) {
            stmt.setInt(1, userId);
            int rowsAffected = stmt.executeUpdate();
            isDeleted = rowsAffected > 0;
            if (isDeleted) {
                System.out.println("User removed successfully!");
            } else {
                System.out.println("No user found with the given ID.");
            }
        } catch (SQLException e) {
            System.err.println("Error removing user: " + e.getMessage());
            e.printStackTrace();
        }
        return isDeleted;
    }
    
    //function to view all users
    public ResultSet getAllUsers(){
        String query = "SELECT id, name, email, password, role FROM users";
        try{
            PreparedStatement stmt = connectionObject.prepareStatement(query);
            return stmt.executeQuery();
        }catch(SQLException ex){
            ex.printStackTrace();
            return null;
        }
    }
}

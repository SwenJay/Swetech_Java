/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
// but then we still have to use the jBCrypt externam library to get the hashPassword working
/**
 *
 * @author RCS
 */
public class AdminLogins {
    // making the object for the db connection
    private Connection connectionObject;
    
    // constructor to ink the db
    public AdminLogins(){
        try {
            String url = "jdbc:mysql://localhost:3306/SweTechMart";
            String user = "root";
            String password = ""; // null since there is no password in my SQL workbench
            
            connectionObject = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // function to perform the signup
    public boolean signup(String name, String email, String password){
        try{
            // hash function for password
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
            
            //inserting in to the database
            String query = "INSERT INTO users (name, email, password, role) VALUES (?,?,?,?)";
            PreparedStatement stmt = connectionObject.prepareStatement(query);
            
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, hashedPassword);
            stmt.setString(4, "Admin"); // the role should be limited to the Admin only in here during the sign up
            
            
            //checking if the data is inserted into the row
            int rowsInserted = stmt.executeUpdate();
            if(rowsInserted > 0){
                System.out.println("Admin has Signed Up Successfully ! ");
                return true;
            }else{
                System.out.println("Admin Sign up has Failed : No rows inserted");
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return false;
    }
    
    
    // function to authenticate the login
    public boolean authenticate(String email, String password) {
        try {
            // Query to get the user by email
            String query = "SELECT email, password, role FROM users WHERE email = ?";
            PreparedStatement stmt = connectionObject.prepareStatement(query);
            stmt.setString(1, email); // Use email from the login attempt
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                String role = rs.getString("role");

                // Debugging: Print out the role and password
                System.out.println("Fetched user - Role: " + role + ", Hashed Password: " + hashedPassword);

                // Check if the role is Admin and the password matches
                if ("Admin".equals(role) && BCrypt.checkpw(password, hashedPassword)) {
                    System.out.println("Login successful!");
                    return true; // Login successful
                } else {
                    System.out.println("Login failed: Incorrect role or password.");
                    System.out.println(BCrypt.checkpw("yourPlainTextPassword", "$2y$10$QChtrTfmRbG0Vc1Xgvgho.uQSwY8K.qJrnYos3ZS0fqY4Witng0U."));

                }
            } else {
                System.out.println("No user found for the email: " + email);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false; // Login failed
    }
    
    // function to get the username when logging in
    
}

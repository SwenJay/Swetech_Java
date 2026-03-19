/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author RCS
 */
public class DatabaseConnection {
    private static Connection connectionObject;
    
    //passing the connections 
    static{
        try{
            String url = "jdbc:mysql://localhost:3306/SweTechMart";
            String user = "root";
            String password = ""; // null since there is no password in my SQL workbench
            
            connectionObject = DriverManager.getConnection(url, user, password);
        }catch(SQLException ex){
            System.err.println(ex);
        }
    }
}

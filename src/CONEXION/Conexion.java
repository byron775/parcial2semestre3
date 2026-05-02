/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONEXION;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author mayqm
 */
public class Conexion {
    

    private static final String url = "jdbc:mysql://localhost:3306/parcial2";
    private static final String USER = "root";
     private static final String PASS = "";

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(url, USER, PASS);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
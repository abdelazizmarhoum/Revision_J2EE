/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connexion;

/**
 *
 * @author mahou
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class connexion {
    public static Connection con;
    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("err pilote: " + e.getMessage());
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("err connexion: " + e.getMessage());
        }
        return con;
    }
    
    public static void main(String[] arg)
    {
        getConnection();
        System.out.println("okkkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
    }
}

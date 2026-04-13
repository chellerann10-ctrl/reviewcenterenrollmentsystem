/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

/**
 *
 * @author Rachelle Ann
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DATABConnection {
    public static Connection getDATABConnection() {
        Connection conn = null;

        try {
            String url = "jdbc:sqlserver://LAPTOP-2RQTA8G8:1433;databaseName=ReviewCenterDB;encrypt=true;trustServerCertificate=true;";
            String user = "review_user";
            String password = "1234";

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return conn;
    }
}

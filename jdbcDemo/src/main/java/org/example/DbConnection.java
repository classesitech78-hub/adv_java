package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private  static final String dburl = "jdbc:mysql://localhost:3306/jdbcdemo";
    private static final String username = "root";
    private static final String password = "root";

    public static Connection getConnection(){
        Connection con = null;

        try{
            con = DriverManager.getConnection(dburl,username,password);
            System.out.println("database connection successfully");
        }catch(SQLException err){
            System.out.println("Database connection failed!");
            err.printStackTrace();
        }
        return con;
    }
}

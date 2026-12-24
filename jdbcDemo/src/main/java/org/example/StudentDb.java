package org.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDb {
   public static  void getData(){
       String querry = "select * from student";

       try{
          Connection con =  DbConnection.getConnection();
           Statement stmt = con.createStatement();

           ResultSet rs = stmt.executeQuery(querry);

           while(rs.next()){
               int id = rs.getInt("id");
               String name = rs.getString("name");
               String course = rs.getString("course");
               int age = rs.getInt("age");
               double marks = rs.getDouble("marks");


               System.out.println(id + " | " + name + " | " + course+" | " + age + " | " + marks);

           }

       }catch (SQLException err){
           err.printStackTrace();
       }
   }
}

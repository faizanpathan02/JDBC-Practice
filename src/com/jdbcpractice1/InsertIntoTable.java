package com.jdbcpractice1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertIntoTable {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcpractice", "root", "Pathan@2001");
            String query = "INSERT INTO student VALUES (3, 'Yash' , 'Akurdi')";
            Statement smt = connection.createStatement();
            smt.execute(query);
            connection.close();
            System.out.println("Inserted Successfully");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

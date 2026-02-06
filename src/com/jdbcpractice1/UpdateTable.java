package com.jdbcpractice1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateTable {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcpractice", "root", "Pathan@2001");
            String query = "UPDATE student SET name = 'Faizan' WHERE rollno = 1";
            Statement smt = connection.createStatement();
            smt.execute(query);
            connection.close();
            System.out.println("Updated Successfully");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

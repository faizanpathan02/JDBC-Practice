package com.jdbcpractice1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcpractice", "root", "Pathan@2001");
            String query = "CREATE TABLE student(rollno int , name varchar(100), address varchar(100))";
            Statement smt = connection.createStatement();
            smt.execute(query);
            connection.close();
            System.out.println("Table Created");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

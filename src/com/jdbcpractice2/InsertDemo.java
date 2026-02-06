package com.jdbcpractice2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertDemo {
    public static void main(String[] args) {
        try {

            //1 Load the Driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //2 Establish the Connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch66db?useSSL=false", "root", "Pathan@2001");

            //3 Create Query
            String query = "INSERT INTO employee (name, age)VALUES ('Faizan', 24),('Arman', 22),('Digvijay', 22),('Nawazish' , 22)";

            //4 Create Statement
            Statement st = con.createStatement();

            //5 Execute Query
            st.execute(query);
            System.out.println("Value inserted successfully");

            //6 Close the connection
            con.close();

        }catch (Exception e){

        }
    }
}

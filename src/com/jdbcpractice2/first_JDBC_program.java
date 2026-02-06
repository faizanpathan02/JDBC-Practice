package com.jdbcpractice2;

import java.sql.*;
public class first_JDBC_program {
    public static void main(String[] args) throws ClassNotFoundException{

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "Pathan@2001";
        String query = "Select * from employee;";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers loaded successfully!!!");

        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection established successfully");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String job_title = rs.getString("job_title");
                double salary = rs.getDouble("salary");
                System.out.println();
                System.out.println("======================");

                System.out.println("ID: "+id);
                System.out.println("NAME: "+name);
                System.out.println("JOB_TITLE: "+job_title);
                System.out.println("SALARY: "+salary);
            }

            rs.close();
            stmt.close();
            con.close();
            System.out.println();
            System.out.println("Connection closed successfully");

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}

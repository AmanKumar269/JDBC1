package com.student;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
public class Update {
	public static void main(String[] args) {
		try {
			
//			Load driver
			Class.forName("org.postgresql.Driver");
			
//			create connection
			String url = "jdbc:postgresql://localhost:5432/jdbc";
			String username = "postgres";
			String password = "root";
			
			Connection connection = DriverManager.getConnection(url,username,password);
			
			
//			create statement 
			
			Statement statement = connection.createStatement();
			
//			Execute statement
			String query = "update student set name ='Sachin' where id = 2;";
			int i = statement.executeUpdate(query);
			System.out.println(i);
			
//			close connection
			connection.close();
			
			System.out.println(connection);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("This is catch block");
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
}

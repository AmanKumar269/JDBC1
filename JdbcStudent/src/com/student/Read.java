package com.student;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;

public class Read {
	public static void main(String[] args) {
		try {
//			Load Driver
			Class.forName("org.postgresql.Driver");
			
//			create connection
			String url = "jdbc:postgresql://localhost:5432/jdbc";
			String username = "postgres";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,username,password);
			
//			create statement
			Statement statement = connection.createStatement();
			
//			execute Statement 
			
//			String query = "Insert into student(id,name) values (8,'Suryansh');";
//			statement.execute(query);
			
//			String query1 = "Insert into student(id,name,age,course,city) values (9,'Aryan',23,'Btech','Bhiwani');";
//			statement.execute(query1);
//			close connection
			connection.close();
			
			System.out.println(connection);
		}catch(ClassNotFoundException c) {
			c.printStackTrace();
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
}

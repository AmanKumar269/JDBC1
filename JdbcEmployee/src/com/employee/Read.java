package com.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Read {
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
			
//			Execute Statement 
			
			String query = "Insert into employee(emp_id,name) values (9,'Suryansh');";
			statement.execute(query);
			
//			close connection
			connection.close();
		}catch(ClassNotFoundException c) {
			c.printStackTrace();
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
}

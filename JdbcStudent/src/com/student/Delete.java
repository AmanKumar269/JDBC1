package com.student;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
public class Delete {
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
			
			Statement statement =connection.createStatement();
			
//			execute statement
			
			String query = "Delete from student where id =8;";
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

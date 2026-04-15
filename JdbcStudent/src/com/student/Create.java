package com.student;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Create {
	public static void main(String[] args) {
		try {
//			load driver 
			Class.forName("org.postgresql.Driver");
			
//			create connection 
			String url = "jdbc:postgresql://localhost:5432/jdbc";
			String username = "postgres";
			String password = "root";
			
			Connection connection = DriverManager.getConnection(url,username,password);
			
//			create statement 
			Statement statement = connection.createStatement();
			
//			Execute Statement 
			String query = "Create table student1 (id int , name varchar);";
			statement.execute(query);
			
//			Close connection
			
			connection.close();
		}catch(ClassNotFoundException c){
			c.printStackTrace();
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
}

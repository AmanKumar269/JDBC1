package com.jsp;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;

public class JdbcSteps {
	public static void main(String[] args) {
		
//		inbuilt api which is provided by sun microsystem
		
//		1. Load driver => we have method called forName . this method will give classnotfound exception .in this method we will provide fully qualified name for driver 
		try {
			Class.forName("org.postgresql.Driver");// Class => it is inbuilt class 
//			create connection 
			String url = "jdbc:postgresql://localhost:5432/learn";
			String username = "postgres";
			String password = "root";
			
//			create connection
			Connection connection = DriverManager.getConnection(url,username,password);
			
//			create statement 
			
			Statement statement = connection.createStatement();
			
//			Execute a statement 
			
			String query = "update student set name ='a';";
			int i = statement.executeUpdate(query);
			System.out.println(i);
			
//			close the connection
			
			connection.close();
			
			
			
			System.out.println(connection);
		}catch(ClassNotFoundException e) {
			System.out.println("This is catch block");
			e.printStackTrace();
	}
		catch(SQLException s) {
			s.printStackTrace();
		}
	}
}

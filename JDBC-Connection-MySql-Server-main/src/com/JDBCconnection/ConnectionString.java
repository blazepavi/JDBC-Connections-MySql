package com.JDBCconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionString {
	
	static final String Db_url = "jdbc:mysql://localhost:3306/seleniumtestdata";
	static final String USER = "root";
	static final String Pass = "Coforge@123456";
	static final String query = "SELECT * FROM seleniumtestdata.book_detl;";
	
	public static void main(String [] args) {
		
		
		try(Connection conn = DriverManager.getConnection(Db_url,USER,Pass);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);){
			
			while(rs.next()) {
				System.out.println("Bno:" +rs.getString("book_no"));
				System.out.println("tit:" +rs.getString("title"));
				System.out.println("scode:" +rs.getString("sub_code"));
				System.out.println("aut:" +rs.getString("author"));
				System.out.println();
			}
			
			
		}catch(SQLException e) {
			
			e.printStackTrace();
			
		}
	}
	

}

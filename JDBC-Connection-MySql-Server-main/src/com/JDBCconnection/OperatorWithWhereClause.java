package com.JDBCconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class OperatorWithWhereClause {
	
	public static void main(String[] args) throws SQLException {
		
		 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/seleniumtestdata","root","Coforge@123456");
		 
		    Statement stml = conn.createStatement();
		    
			
			String st1  = "SELECT * FROM book_detl WHERE SUB_CODE='BIO';";
			System.out.println( st1);	
			
			conn.close();
			
			 
//			String st2  = "SELECT * FROM book_detl WHERE SUB_CODE='bio';";
//			String st3  = "SELECT * FROM book_detl WHERE SUB_CODE='Bio';";
//			String st4  = "SELECT * FROM book_detl WHERE author='ian';";
//			String st5  = "SELECT * FROM book_detl WHERE price > 300;";
//			String st6  = "SELECT * FROM book_detl WHERE price > 250;";
//			String st7  = "SELECT * FROM book_detl WHERE price < 250;";
//			String st8  = "SELECT * FROM book_detl WHERE sub_code='phy' AND price > 300;";
//			String st9  = "SELECT * FROM book_detl WHERE sub_code='phy' OR price > 300;";
//			String st10 = "SELECT * FROM book_detl WHERE sub_code IN('bio','mat');";
//			String st11 = "SELECT * FROM book_detl WHERE price BETWEEN 300 AND 700;";
//			String st12 = "SELECT CURRENT_DATE + INTERVAL 3 MONTH;";
//			String st13 = "SELECT CURRENT_DATE + INTERVAL 3 YEAR;";
//			String st14 = "SELECT CURRENT_DATE + INTERVAL 3 DAY;";
//			String st15 = "SELECT CURRENT_DATE - INTERVAL 3 MONTH;";
//			String st16 = "SELECT CURRENT_DATE - INTERVAL 3 YEAR;";
//			String st17 = "SELECT CURRENT_DATE - INTERVAL 3 DAY;";
//			String st18 = "SELECT MIN(price), MAX(price), SUM(price), AVG(price), COUNT(*) FROM book_detl;";

		    
		    
	}

}

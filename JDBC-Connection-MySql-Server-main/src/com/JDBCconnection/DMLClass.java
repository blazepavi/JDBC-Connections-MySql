package com.JDBCconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DMLClass {
	
	
	 public static void main(String[] args) throws SQLException {
		 
		 Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/seleniumtestdata","root","Coforge@123456");
		 
	    Statement stml = conn.createStatement();
	    

String s1BookDetail =
    "INSERT INTO book_detl VALUES " +"('BI100','DNA','Bio','Watson','XYZ','S','unkn',575.0000)," +
    "('BI200','DNA','Bio','Watson','DEF','S','unkn',575.0000)," +
    "('BI303','DNA','Bio','Watson','GHI','S','unkn',578.0000)," +
    "('BI403','DNA','Bio','Watson','JKL','S','unkn',577.0000)," +
    "('BI503','DNA','Bio','Watson','NOP','S','unkn',576.0000)," +
    "('BI603','DNA','Bio','Watson','QRT','S','unkn',575.0000)," +
    "('BI703','DNA','Bio','Watson','UVW','S','unkn',574.0000)," +
    "('BI803','DNA','Bio','Watson','YZX','S','unkn',573.0000)," +
    "('BI903','DNA','Bio','Watson','LKM','S','unkn',572.0000)," +
    "('BI804','DNA','Bio','Watson','WER','S','unkn',571.0000)";   


	    stml.execute(s1BookDetail);
	    System.out.println("Statement1 Executed");
	    

//String s2StudentDetail =
//    "INSERT INTO book_detl VALUES " +"('BI100','DNA','Bio','Watson','XYZ','S','unkn',575.0000)," +
//    "('S011','Rupal','Mat',NULL)," +
//    " ('S021','komal','Mat',NULL)," +
//    "('S031','abcv','Mat',NULL)," +
//    "('S041','harshit','Mat',NULL)," +
//    "('S051','rupali','Mat',NULL)," +
//    "('S061','Ashutosh','Mat',NULL)," +
//    "('S071','Name5','Mat',NULL)," +
//    "('S081','Name7','Mat',NULL)" 
//     ;

//
//stml.execute(s2StudentDetail);
//System.out.println("Statement2 Executed");
//	    conn.close();
//	    		
//	 
	 
	 }
	
	 
		
		

}

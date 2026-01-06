package com.CSVreader;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import au.com.bytecode.opencsv.CSVReader;
 

public class CSVReaderMySql {
	 
	public static void main(String[] args) throws IOException, SQLException   {
		
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/seleniumtestdata","root","Coforge@123456");
		 
	    Statement stml = conn.createStatement();

        String filePath = "D:\\Automation\\JDBC-Connection-MySql-Server\\TestData\\data.csv";

         try (CSVReader reader = new CSVReader(new FileReader(filePath), ',')) {

            String[] row;

             
            reader.readNext();

            while ((row = reader.readNext()) != null) {
 

                String bookNumber = row[0];
                String title      = row[1];
                String subCode    = row[2];
                String author     = row[3];
                String publisher  = row[4];
                String status     = row[5];
                String yop        = row[6];
                String price      = row[7];

                System.out.println(
                    bookNumber  + title   + subCode + 
                    author +   publisher   + status  +
                    yop + price);
                
                

                	String s1BookDetail = "INSERT INTO book_detl2 (book_no, title, sub_code, author, publisher, status, yop, price) VALUES (" + "'" + bookNumber + "'," +"'" + title.replace("'", "''") + "'," +       "'" + subCode + "'," +"'" + author.replace("'", "''") + "'," +       "'" + publisher.replace("'", "''") + "'," +    "'" + status + "'," + "'" + yop + "'," +  price + ")";
                		stml.execute(s1BookDetail);
                	  System.out.println(s1BookDetail);
                		System.out.println("Statement1 Executed : data from excel sheet");
            }
            



            
             
        

        }
        }
        }

package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class InsertDatainTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//String insertdata = "INSERT INTO BRAND (bname , bprice)VALUES(?,?)";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");
			/*   for prepared satement
			 * PreparedStatement pp = con.prepareStatement(insertdata); pp.setString(1,
			 * "Nike"); pp.setInt(2, 3500); pp.executeUpdate();
			 * 
			 * pp.setString(1, "puma"); pp.setInt(2, 4000); pp.executeUpdate();
			 * 
			 * pp.setString(1, "crockes"); pp.setInt(2, 5500); pp.executeUpdate();
			 */
			
			
			Statement s=con.createStatement();
			String s1="INSERT INTO BRAND (bname,bprice) VALUES('iphone',100000)";
			String s2="INSERT INTO BRAND (bname,bprice) VALUES('oppo',20000)";
			String s3="INSERT INTO BRAND (bname,bprice) VALUES('google',30000)";
			String s4="INSERT INTO BRAND (bname,bprice) VALUES('realme',15600)";
			
			s.execute(s1);
			s.execute(s2);
			s.execute(s3);
			s.execute(s4);
			System.out.println("donee ");

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}

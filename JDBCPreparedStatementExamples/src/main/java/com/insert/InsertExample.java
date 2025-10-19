package com.insert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class InsertExample {

	public static void main(String[] args) {
		try {

			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			String insert = "INSERT INTO book (bname,bprice) VALUES(?,?)";
			PreparedStatement p = con.prepareStatement(insert);
			p.setString(1, "java");
			p.setInt(2, 850);
			p.executeUpdate();

			p.setString(1, "python");
			p.setInt(2, 550);
			p.executeUpdate();

			p.setString(1, "salesforce");
			p.setInt(2, 1000);
			p.executeUpdate();

			System.out.println("done");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}

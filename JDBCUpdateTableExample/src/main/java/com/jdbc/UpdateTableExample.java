package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateTableExample {

	public static void main(String[] args) {
		try {

			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");
			Statement st = con.createStatement();
			String s = "UPDATE brand  SET bprice=50000 WHERE bname='OPPO'";

			st.executeUpdate(s);
			System.out.println("doneee ");

		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}

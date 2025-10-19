package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTableExample {

	public static void main(String[] args) {

		String createTable = "CREATE TABLE Brand (" + "id INT PRIMARY KEY AUTO_INCREMENT, "
				+ "bname VARCHAR(20) NOT NULL, " + "bprice INT)";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			Statement st = con.createStatement();
			st.execute(createTable);
			System.out.println("Table will be created ");

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}

package com.selectdata;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RetriveDataExample {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			String select = "SELECT * FROM book";
			PreparedStatement p = con.prepareStatement(select);
			p.executeQuery();
			ResultSet rs = p.executeQuery();
			while (rs.next()) {
				System.out.println("Book id :" + rs.getInt("id") + "---" + "Book name:" + rs.getString("bname") + "---"
						+ "Book price:" + rs.getInt("bprice"));

			}
			System.out.println("comming is data");
			con.close();
		} catch (Exception e) {
			// TODO: handle exception
		}

	}
}
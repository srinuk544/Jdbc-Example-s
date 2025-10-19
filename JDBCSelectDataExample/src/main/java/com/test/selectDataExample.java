package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class selectDataExample {

	public static void main(String[] args) {

		try {

			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			Statement s = con.createStatement();
			String qua = "select *  from brand";

			ResultSet rs = s.executeQuery(qua);

			while (rs.next()) {

				int id = rs.getInt("id");
				String name = rs.getString("bname");
				int price = rs.getInt("bprice");

			System.out.println("Barand id:" + id + "--" + "Brand name:" + name + "---" + "Brand price:" + price);
				
				System.out.println("==================");
				
				System.out.println("Brand name:"+  name);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}

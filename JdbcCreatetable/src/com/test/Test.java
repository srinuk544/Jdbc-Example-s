package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Test {

	static String s= 
			"create table product(pid int(5) unique,pname varchar(20) not null,pprice int(5) not null)"
	;

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			Statement st = con.createStatement();
			st.execute(s);
			System.out.println("yeah done ");
			st.close();

		} catch (Exception e) {
			System.out.println(e);
			
		}
	}

}

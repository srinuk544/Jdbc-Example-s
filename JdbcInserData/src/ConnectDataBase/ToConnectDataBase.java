package ConnectDataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ToConnectDataBase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");
			Statement s = con.createStatement();
			/*
			 * s.
			 * executeUpdate("INSERT INTO student (sid, sname, sage, smarks) VALUES (2, 'srinu', 24, 85)"
			 * ); s.
			 * executeUpdate("INSERT INTO student (sid, sname, sage, smarks) VALUES (3, 'ravi', 22, 90)"
			 * ); s.
			 * executeUpdate("INSERT INTO student (sid, sname, sage, smarks) VALUES (4, 'kiran', 23, 88)"
			 * ); System.out.println("recordes inserted");
			 */

			s.executeUpdate("INSERT INTO student (sid,sname,sage,smarks) VALUES (1,'katta',26,55)");
			int result = s.executeUpdate("UPDATE student SET sname='vasu', sage=30,smarks=100,WHERE sid=1");

			System.out.println(result + "result will be update");
			System.out.println("inserted");
			con.close();

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.toString());
		}

	}
}
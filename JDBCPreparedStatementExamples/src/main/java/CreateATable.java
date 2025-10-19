import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateATable {

	public static void main(String[] args) {

		  String createTable = "CREATE TABLE book ("
	                + "id INT NOT NULL PRIMARY KEY AUTO_INCREMENT, "
	                + "bname VARCHAR(50) NOT NULL, "
	                + "bprice INT NOT NULL)";

		try {

			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");
			Statement st = con.createStatement();
			st.execute(createTable);
			System.out.println("Done");

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class PreparedStatementExample {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			PreparedStatement pp = con.prepareStatement("insert into product values(?,?,?)");
			pp.setInt(1, 1);
			pp.setString(2, "Iphone");

			pp.setInt(3, 85000);
			pp.execute();
			System.out.println("insersted");
		} catch (Exception e) {
			// TODO: handle exception

			System.out.println(e.toString());
		}

	}
}

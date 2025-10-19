import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdatetoTheDataBase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb", "root", "srinu123");

			Statement st = con.createStatement();
			//st.executeQuery("SELECT * FROM student");
			
			int result=st.executeUpdate("delete from student where sid=1");  
			System.out.println( result+"yes getting the data from the data base");

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.toString());
		}

	}

}

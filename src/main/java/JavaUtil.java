
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;

public class JavaUtil {

	static {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/newproject";
		String user = "root";
		String password = "root";

		return DriverManager.getConnection(url, user, password);
	}

	public static void closeConnection(Connection con, Statement pst) throws SQLException {
		if (pst != null)
			pst.close();
		if (con != null)
			con.close();

	}

}



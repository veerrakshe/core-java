package example1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingleToneConnection {
	private SingleToneConnection() {

	}

	private static Connection con;

	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		if (con == null) {
			Class.forName("com.mysql.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeedetails", "root", "root");
		}

		return con;
	}
}

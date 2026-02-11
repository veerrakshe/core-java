package example1;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class executeUpdate {
	public static void main(String[] args) {
		try {
			Connection con = SingleToneConnection.getConnection();

			String query = "update employee set emp_address = 'Pantnagar' where emp_name = 'Aditya'";

			Statement stmt = con.createStatement();

			stmt.executeUpdate(query);

			con.close();

			System.out.println("Data Updated");

		} catch (Exception e) {

			System.out.println(e);
			// TODO: handle exception
		}
	}

}

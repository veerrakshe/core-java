package example1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delete {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeedetails", "root", "root");

			String query = "delete from employee where emp_id = 105";

			Statement stmt = con.createStatement();

			stmt.execute(query);

			con.close();

			System.out.println("Deleted Succesfully");
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}

package example1;

import java.sql.Connection;
import java.sql.Statement;

public class Insert {
	public static void main(String[] args) {
		try {

			Connection con = SingleToneConnection.getConnection(); // Connection

			String query = "insert into employee values(106, 'Tejas', 'Nagpur')";// Create Query

			Statement stmt = con.createStatement();// Create statement

			stmt.execute(query);// Execute the query

			con.close();// Connection Closed

			System.out.println("Data Inserted");

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}

}

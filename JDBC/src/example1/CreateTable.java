package example1;

import java.sql.Connection;
import java.sql.Statement;

public class CreateTable {

	public static void main(String[] args) {
		try {

			Connection con = SingleToneConnection.getConnection(); // Connection

			String query = "Create table employee1(eid int, ename varchar(20))";// Create Query

			Statement stmt = con.createStatement();// Create statement

			stmt.execute(query);// Execute the query

			con.close();// Connection Closed

			System.out.println("Table Created");

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}

	}

}

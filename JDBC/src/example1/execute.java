package example1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class execute {
	public static void main(String[] args) {
		try {
//			1.Load the Driver
			Class.forName("com.mysql.jdbc.Driver");

//			2. Establish the Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employeedetails", "root", "root");

//			3. create the query.
			String query = " insert into employee value(101, 'Veer', 'Mumbai'), (102, 'Aditya', 'Pune'), (103, 'Kshitij', 'Pune');";

//			4. Create Statement
			Statement stm = con.createStatement();

//			5.Execute the query
			stm.execute(query);

//			6. Close the connection.
			con.close();

			System.out.println("Data Inserted");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}

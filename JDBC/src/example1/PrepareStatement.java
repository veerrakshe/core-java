package example1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Iterator;
import java.util.Scanner;

public class PrepareStatement {
	static Connection con;

	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);

			Connection con = SingleToneConnection.getConnection();

			System.out.println("Enter number of Enteries:- ");
			int count = sc.nextInt();

			for (int i = 0; i < count; i++) {
				String query = "Insert into employee values (?,?,?)";
				PreparedStatement pstmt = con.prepareStatement(query);
				System.out.println("Enter the ID:- ");
				int id = sc.nextInt();
				pstmt.setInt(1, id);
				System.out.println("Enter the Name:- ");
				String name = sc.next();
				pstmt.setString(2, name);
				System.out.println("Enter the Address:- ");
				String add = sc.next();
				pstmt.setString(3, add);

				pstmt.executeUpdate();
			}
			sc.close();

		} catch (Exception e) {
			System.out.println(e);
		} finally {
			try {
				con.close();

			} catch (Exception e2) {
				System.out.println(e2);
			}
		}
	}

}

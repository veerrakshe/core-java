package JdbcProject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Implementation implements UserService {

	Scanner sc = new Scanner(System.in);
	static Connection con;

	@Override
	public void addUser() {
		try {
			Connection con = SingleTon.getConnection();

			System.out.println("Enter the number of entries:- ");
			int count = sc.nextInt();

			for (int u = 0; u < count; u++) {
				String query = "insert into user values(?, ?, ?, ?, ?);";
				PreparedStatement pstmt = con.prepareStatement(query);
				System.out.println("Enter Id:- ");
				pstmt.setInt(1, sc.nextInt());
				System.out.println("Enter Name:- ");
				pstmt.setString(2, sc.next());
				System.out.println("Enter the Address:- ");
				pstmt.setString(3, sc.next());
				System.out.println("Enter the Salary:- ");
				pstmt.setInt(4, sc.nextInt());
				System.out.println("Enter the Age:- ");
				pstmt.setInt(5, sc.nextInt());

				pstmt.execute();

			}
			System.out.println("Data Inserted");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	@Override
	public void displayUser() {
		try {
			Connection con = SingleTon.getConnection();

			String query = "select * from user;";

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(query);

			while (rs.next()) {
				System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4)
						+ "  " + rs.getInt(5));
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	@Override
	public void updateUser() {
		Connection con = null;
		try {
			con = SingleTon.getConnection();

			System.out.println("ENTER THE ID TO BE UPDATED:- ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("What do you want to update?");
			System.out.println("1. Name");
			System.out.println("2. Address");
			System.out.println("3. Salary");
			System.out.println("4. Age");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.println("ENTER THE UPDATED NAME:- ");
				String newName = sc.next();

				String query = "UPDATE user SET uName = ? where uid = ?;";

				PreparedStatement pstmt = con.prepareStatement(query);

				pstmt.setString(1, newName);
				pstmt.setInt(2, id);
				pstmt.executeUpdate();
				System.out.println("Updated Succesfully!!!!");
				break;
			}
			case 2: {
				System.out.println("ENTER THE UPDATED ADDRESS:- ");
				String newAdd = sc.next();

				String query = "UPDATE user SET uAddress = ? where uid = ?;";

				PreparedStatement pstmt = con.prepareStatement(query);

				pstmt.setString(1, newAdd);
				pstmt.setInt(2, id);
				pstmt.executeUpdate();
				System.out.println("Updated Succesfully!!!!");
				break;
			}
			case 3: {
				System.out.println("ENTER THE UPDATED SALARY:- ");
				String newSalary = sc.next();

				String query = "UPDATE user SET uSalary = ? where uid = ?;";

				PreparedStatement pstmt = con.prepareStatement(query);

				pstmt.setString(1, newSalary);
				pstmt.setInt(2, id);
				pstmt.executeUpdate();
				System.out.println("Updated Succesfully!!!!");
				break;
			}
			case 4: {
				System.out.println("ENTER THE UPDATED AGE:- ");
				String newAge = sc.next();

				String query = "UPDATE user SET uAge = ? where uid = ?;";

				PreparedStatement pstmt = con.prepareStatement(query);

				pstmt.setString(1, newAge);
				pstmt.setInt(2, id);
				pstmt.executeUpdate();
				System.out.println("Updated Succesfully!!!!");
				break;
			}
			default:
				System.out.println("INVALID CHOICE");
				return;
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	@Override
	public void deleteUser() {
		try {
			Connection con = SingleTon.getConnection();

			String query = "delete from user where uid = ?";

			PreparedStatement pstmt = con.prepareStatement(query);

			System.out.println("Enter the id to be Deleted:-");
			pstmt.setInt(1, sc.nextInt());

			pstmt.executeUpdate();

			System.out.println("User Deleted Succesfully!!!!");

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	@Override
	public void diplayUserInDescUsingSalary() {
		try {
			Connection con = SingleTon.getConnection();

			String query = "select * from user order by uSalary desc;";

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(query);

			while (rs.next()) {
				System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4)
						+ "  " + rs.getInt(5));
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	@Override
	public void displayUserInAscUsingUserAge() {
		try {
			Connection con = SingleTon.getConnection();

			String query = "select * from user order by uAge;";

			Statement stmt = con.createStatement();

			ResultSet rs = stmt.executeQuery(query);

			while (rs.next()) {
				System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4)
						+ "  " + rs.getInt(5));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	@Override
	public void closeConnection() {
		try {
			con.close();
			sc.close();
		} catch (Exception e) {
			// TODO: handle exception
		}

	}
}

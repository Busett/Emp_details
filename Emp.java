
package Empolyee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Emp {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Emp", "root", "Lakshmi@3369");

		Scanner sc = new Scanner(System.in);

		System.out.println("======== Employee Database System ========");
		System.out.println("1.Add employee data");
		System.out.println("2.View employees data");
		System.out.print("Enter your perference: ");
		int y = sc.nextInt();
		switch (y) {
		case 1:
			System.out.println("-------------------------");
			System.out.println("Enter Employee Details:");
			System.out.println("-------------------------");
			System.out.println("Enter ID: ");
			int id = sc.nextInt();
			System.out.println("Enter Name: ");
			String name = sc.next();
			System.out.println("Enter Department: ");
			String dep = sc.next();
			System.out.println("Enter Location: ");
			String loc = sc.next();
			System.out.println("Enter Salary: ");
			int sal = sc.nextInt();

			String sql = "insert into employee values(?,?,?,?,?)";
			PreparedStatement pmst = conn.prepareStatement(sql);
			pmst.setInt(1, id);
			pmst.setString(2, name);
			pmst.setString(3, dep);
			pmst.setString(4, loc);
			pmst.setInt(5, sal);
			int x = pmst.executeUpdate();
			if (x > 0) {
				System.out.println("Employee Data Inserted");
			}else {
				System.out.println("no data found");
			}
			break;
		case 2:
			Statement statement = conn.createStatement();
			ResultSet rs = statement.executeQuery("select * from employee");
			while (rs.next()) {
				System.out.println();
				System.out.println("-------------------------");
				System.out.println("Employee Details:");
				System.out.println("-------------------------");
				System.out.println("ID: " + rs.getInt(1));
				System.out.println("Name: " + rs.getString(2));
				System.out.println("Department: " + rs.getString(3));
				System.out.println("Location: " + rs.getString(4));
				System.out.println("Salary: " + rs.getString(5));
			}
		}

		conn.close();
	}
}

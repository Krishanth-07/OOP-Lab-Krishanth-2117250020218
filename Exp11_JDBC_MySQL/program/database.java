package exp11;

import java.sql.*;
import java.util.Scanner;

public class database {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Database Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Database Password: ");
        String password = sc.nextLine();
        System.out.print("Enter Database URL: ");
        String url = sc.nextLine();
        System.out.print("Enter SQL Query: ");
        String query = sc.nextLine();
        System.out.print("Enter JDBC Driver: ");
        String driver = sc.nextLine();

        try {
            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully.");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            boolean hasData = false;
            System.out.println("ID\tMarks\tName");
            while (rs.next()) {
                hasData = true;
                System.out.println(rs.getInt(1) + "\t" + rs.getInt(3) + "\t" + rs.getString(2));
            }

            if (!hasData) {
                System.out.println("No records found.");
            } else {
                System.out.println("All records are displayed correctly.");
            }

            con.close();
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: " + e.getMessage());
        } catch (SQLSyntaxErrorException e) {
            if (e.getErrorCode() == 1146) {
                System.out.println("SQL Exception: Table doesn't exist.");
            } else if (e.getErrorCode() == 1049) {
                System.out.println("Connection failed / Unknown database error.");
            } else {
                System.out.println("SQLSyntaxErrorException: " + e.getMessage());
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1045) {
                System.out.println("Access denied for user.");
            } else if ("08S01".equals(e.getSQLState())) {
                System.out.println("Unable to connect to database.");
            } else {
                System.out.println("SQL error: " + e.getMessage());
            }
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}

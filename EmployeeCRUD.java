import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root"; // change as per your MySQL setup
    private static final String PASSWORD = "yourpassword"; // change as per your MySQL setup

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n---- Employee Database Menu ----");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addEmployee(conn, sc);
                        break;
                    case 2:
                        viewEmployees(conn);
                        break;
                    case 3:
                        updateEmployee(conn, sc);
                        break;
                    case 4:
                        deleteEmployee(conn, sc);
                        break;
                    case 5:
                        System.out.println("Exiting the program...");
                        conn.close();
                        sc.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Employee
    private static void addEmployee(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter employee name: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        String query = "INSERT INTO employees (name, salary) VALUES (?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, name);
        pstmt.setDouble(2, salary);

        int rows = pstmt.executeUpdate();
        System.out.println(rows > 0 ? "Employee added successfully!" : "Failed to add employee.");
    }

    // View Employees
    private static void viewEmployees(Connection conn) throws SQLException {
        String query = "SELECT * FROM employees";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("\n---- Employee List ----");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                               ", Name: " + rs.getString("name") +
                               ", Salary: " + rs.getDouble("salary"));
        }
    }

    // Update Employee
    private static void updateEmployee(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new salary: ");
        double salary = sc.nextDouble();

        String query = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, name);
        pstmt.setDouble(2, salary);
        pstmt.setInt(3, id);

        int rows = pstmt.executeUpdate();
        System.out.println(rows > 0 ? "Employee updated successfully!" : "Employee not found.");
    }

    // Delete Employee
    private static void deleteEmployee(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter employee ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM employees WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setInt(1, id);

        int rows = pstmt.executeUpdate();
        System.out.println(rows > 0 ? "Employee deleted successfully!" : "Employee not found.");
    }
}

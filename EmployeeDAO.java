import java.sql.*;

public class EmployeeDAO {

    // ADD EMPLOYEE
    public void addEmployee(String name, double salary) {
        String sql = "INSERT INTO employees(name, salary) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setDouble(2, salary);
            pst.executeUpdate();
            System.out.println("Employee Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW EMPLOYEES
    public void viewEmployees() {
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            System.out.println("\nID\tName\tSalary");
            System.out.println("-----------------------------");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" +
                                   rs.getString("name") + "\t" +
                                   rs.getDouble("salary"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE EMPLOYEE
    public void updateEmployee(int id, double salary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setDouble(1, salary);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Employee Updated Successfully!");
            else
                System.out.println("Employee Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE EMPLOYEE
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully!");
            else
                System.out.println("Employee Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

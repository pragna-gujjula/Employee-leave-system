import java.sql.*;

public class LeaveService {

    public Employee login(int empId, String password) {
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM Employee WHERE emp_id=? AND password=?"
            );
            ps.setInt(1, empId);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Employee(rs.getInt("emp_id"), rs.getString("name"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public void applyLeave(int empId, String leaveType) {
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO LeaveRequest(emp_id, leave_type, status) VALUES (?, ?, 'PENDING')"
            );
            ps.setInt(1, empId);
            ps.setString(2, leaveType);
            ps.executeUpdate();
            System.out.println("Leave applied successfully!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void viewHistory(int empId) {
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM LeaveRequest WHERE emp_id=?"
            );
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            System.out.println("\nYour Leave History:");
            while (rs.next()) {
                System.out.println(rs.getInt("leave_id") + " | "
                    + rs.getString("leave_type") + " | "
                    + rs.getString("status"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // Manager functions (simple)
    public void listPending() {
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT lr.leave_id, lr.emp_id, e.name, lr.leave_type FROM LeaveRequest lr JOIN Employee e ON lr.emp_id=e.emp_id WHERE lr.status='PENDING'"
            );
            ResultSet rs = ps.executeQuery();
            System.out.println("\nPending Requests:");
            while (rs.next()) {
                System.out.println(rs.getInt("leave_id") + " | emp:" + rs.getInt("emp_id") + " | " + rs.getString("name") + " | " + rs.getString("leave_type"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateStatus(int leaveId, String status) {
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE LeaveRequest SET status=? WHERE leave_id=?"
            );
            ps.setString(1, status);
            ps.setInt(2, leaveId);
            int updated = ps.executeUpdate();
            System.out.println("Rows updated: " + updated);
        } catch (Exception e) { e.printStackTrace(); }
    }
}

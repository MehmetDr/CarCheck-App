package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.User;

public class UserDAO {

    /**
     * Tries to insert a user (either OWNER or EMPLOYEE).
     * Returns true if successful, false otherwise.
     */
    public boolean insert(User user) {
        String sql = "INSERT INTO users(username, password, role, full_name, company_id) VALUES(?,?,?,?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword()); // Hash logic should apply here in the future
            pstmt.setString(3, user.getRole());
            pstmt.setString(4, user.getFullName());
            pstmt.setInt(5, user.getCompanyId());
            pstmt.executeUpdate();
            System.out.println("User {" + user.getRole() + "} added successfully.");
            return true;
        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Authenticate user with their username and password.
     * @return User object if login successful, null if failed.
     */
    public User login(String username, String password) {
        String sql = "SELECT id, username, role, full_name, company_id FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Ignore returning password back for security, even though it's local MVP.
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        "HIDDEN", 
                        rs.getString("role"),
                        rs.getInt("company_id"),
                        rs.getString("full_name")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error authenticating user: " + e.getMessage());
        }
        return null;
    }

    public List<User> getAllEmployees(int companyId) {
        String sql = "SELECT id, username, password, full_name, company_id, role FROM users WHERE company_id = ? AND role != 'OWNER'";
        List<User> employees = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, companyId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getInt("company_id"),
                        rs.getString("full_name")
                );
                employees.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return employees;
    }
    /**
     * Used by Company Owner: get all employees under their specific company.
     */
    public List<User> getEmployeesByCompany(int companyId) {
        String sql = "SELECT id, username, role, full_name FROM users WHERE company_id = ? AND role != 'OWNER'";
        List<User> employees = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, companyId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                User emp = new User();
                emp.setId(rs.getInt("id"));
                emp.setUsername(rs.getString("username"));
                emp.setRole(rs.getString("role"));
                emp.setFullName(rs.getString("full_name"));
                emp.setCompanyId(companyId);
                employees.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return employees;
    }

    /**
     * Deletes an employee from the database, ensuring they belong to the correct company.
     * @return true if successful
     */
    public boolean deleteEmployee(int userId, int companyId) {
        String sql = "DELETE FROM users WHERE id = ? AND company_id = ? AND role != 'OWNER'";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, userId);
            pstmt.setInt(2, companyId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }
}

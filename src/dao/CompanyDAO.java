package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Company;

public class CompanyDAO {

    public void insert(Company company) {
        String sql = "INSERT INTO companies(name, address, phone) VALUES(?,?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, company.getName());
            pstmt.setString(2, company.getAddress());
            pstmt.setString(3, company.getPhone());
            pstmt.executeUpdate();
            System.out.println("Company added successfully.");
        } catch (SQLException e) {
            System.out.println("Error inserting company: " + e.getMessage());
        }
    }

    public List<Company> getAllCompanies() {
        String sql = "SELECT id, name, address, phone FROM companies";
        List<Company> companies = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Company company = new Company(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone")
                );
                companies.add(company);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching companies: " + e.getMessage());
        }
        return companies;
    }
}

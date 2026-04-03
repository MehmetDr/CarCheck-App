package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Mechanic;

public class MechanicDAO {

    public void insert(Mechanic mechanic) {
        String sql = "INSERT INTO mechanics(first_name, last_name, company_id) VALUES(?,?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, mechanic.getFirstName());
            pstmt.setString(2, mechanic.getLastName());
            pstmt.setInt(3, mechanic.getCompanyId());
            pstmt.executeUpdate();
            System.out.println("Mechanic added successfully.");
        } catch (SQLException e) {
            System.out.println("Error inserting mechanic: " + e.getMessage());
        }
    }

    public List<Mechanic> getAllMechanics() {
        String sql = "SELECT id, first_name, last_name, company_id FROM mechanics";
        List<Mechanic> mechanics = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Mechanic mechanic = new Mechanic(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("company_id")
                );
                mechanics.add(mechanic);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching mechanics: " + e.getMessage());
        }
        return mechanics;
    }
}

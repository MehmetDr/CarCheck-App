package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.ReplacedPart;

public class ReplacedPartDAO {

    public void insert(ReplacedPart replacedPart) {
        String sql = "INSERT INTO vehicle_replaced_parts(vehicle_id, part_id, mechanic_id, company_id, replacement_date, notes, price, labor_cost) VALUES(?,?,?,?,?,?,?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, replacedPart.getVehicleId());
            pstmt.setInt(2, replacedPart.getPartId());
            pstmt.setInt(3, replacedPart.getMechanicId());
            pstmt.setInt(4, replacedPart.getCompanyId());
            pstmt.setString(5, replacedPart.getReplacementDate());
            pstmt.setString(6, replacedPart.getNotes());
            pstmt.setDouble(7, replacedPart.getPrice());
            pstmt.setDouble(8, replacedPart.getLaborCost());
            pstmt.executeUpdate();
            System.out.println("Replaced part log added successfully.");
        } catch (SQLException e) {
            System.out.println("Error inserting replaced part: " + e.getMessage());
        }
    }

    public List<ReplacedPart> getReplacedPartsByVehicleId(int vehicleId) {
        String sql = "SELECT id, vehicle_id, part_id, mechanic_id, company_id, replacement_date, notes, price, labor_cost FROM vehicle_replaced_parts WHERE vehicle_id = ?";
        List<ReplacedPart> replacedParts = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, vehicleId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                ReplacedPart part = new ReplacedPart(
                        rs.getInt("id"),
                        rs.getInt("vehicle_id"),
                        rs.getInt("part_id"),
                        rs.getString("replacement_date"),
                        rs.getInt("mechanic_id"),
                        rs.getInt("company_id"),
                        rs.getString("notes"),
                        rs.getDouble("price"),
                        rs.getDouble("labor_cost")
                );
                replacedParts.add(part);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching replaced parts for vehicle " + vehicleId + ": " + e.getMessage());
        }
        return replacedParts;
    }
}

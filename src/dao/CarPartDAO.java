package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.CarPart;

public class CarPartDAO {

    public void insert(CarPart carPart) {
        String sql = "INSERT INTO car_parts(name, features_description) VALUES(?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, carPart.getName());
            pstmt.setString(2, carPart.getFeaturesDescription());
            pstmt.executeUpdate();
            System.out.println("Car Part catalog entry added successfully.");
        } catch (SQLException e) {
            System.out.println("Error inserting car part: " + e.getMessage());
        }
    }

    public List<CarPart> getAllCarParts() {
        String sql = "SELECT id, name, features_description FROM car_parts";
        List<CarPart> carParts = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                CarPart part = new CarPart(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("features_description")
                );
                carParts.add(part);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching car parts: " + e.getMessage());
        }
        return carParts;
    }
}

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Vehicle;
import models.CustomerVehicleDTO;

public class VehicleDAO {

    public void insert(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles(license_plate, chassis_number, brand, model, year, mileage, last_maintenance_date, customer_id) VALUES(?,?,?,?,?,?,?,?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, vehicle.getLicensePlate());
            pstmt.setString(2, vehicle.getChassisNumber());
            pstmt.setString(3, vehicle.getBrand());
            pstmt.setString(4, vehicle.getModel());
            pstmt.setInt(5, vehicle.getYear());
            pstmt.setInt(6, vehicle.getMileage());
            pstmt.setString(7, vehicle.getLastMaintenanceDate());
            pstmt.setInt(8, vehicle.getCustomerId());
            pstmt.executeUpdate();
            System.out.println("Vehicle added successfully.");
        } catch (SQLException e) {
            System.out.println("Error inserting vehicle: " + e.getMessage());
        }
    }

    public List<Vehicle> getAllVehicles() {
        String sql = "SELECT id, license_plate, chassis_number, brand, model, year, mileage, last_maintenance_date, customer_id FROM vehicles";
        List<Vehicle> vehicles = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Vehicle vehicle = new Vehicle(
                        rs.getInt("id"),
                        rs.getString("license_plate"),
                        rs.getString("chassis_number"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getInt("mileage"),
                        rs.getString("last_maintenance_date"),
                        rs.getInt("customer_id")
                );
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching vehicles: " + e.getMessage());
        }
        return vehicles;
    }

    public List<CustomerVehicleDTO> getCustomerVehicles() {
        String sql = "SELECT v.id as vehicle_id, c.id as customer_id, c.first_name, c.last_name, c.phone, v.license_plate, v.brand, v.model " +
                     "FROM vehicles v " +
                     "INNER JOIN customers c ON v.customer_id = c.id " +
                     "ORDER BY v.id DESC";
                     
        List<CustomerVehicleDTO> list = new ArrayList<>();

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
                CustomerVehicleDTO dto = new CustomerVehicleDTO(
                        rs.getInt("vehicle_id"),
                        rs.getInt("customer_id"),
                        fullName,
                        rs.getString("phone"),
                        rs.getString("license_plate"),
                        rs.getString("brand"),
                        rs.getString("model")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching customer vehicles: " + e.getMessage());
        }
        return list;
    }
}

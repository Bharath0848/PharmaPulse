package com.pharmapulse.dao;

import model.Medicine;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    // Add medicine
    public boolean addMedicine(Medicine med) {
        String sql = "INSERT INTO Medicine (name, batch_no, expiry_date, price, quantity, barcode) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, med.getName());
            ps.setString(2, med.getBatchNo());
            ps.setDate(3, Date.valueOf(med.getExpiryDate()));
            ps.setDouble(4, med.getPrice());
            ps.setInt(5, med.getQuantity());
            ps.setString(6, med.getBarcode());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update medicine
    public boolean updateMedicine(Medicine med) {
        String sql = "UPDATE Medicine SET name=?, batch_no=?, expiry_date=?, price=?, quantity=?, barcode=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, med.getName());
            ps.setString(2, med.getBatchNo());
            ps.setDate(3, Date.valueOf(med.getExpiryDate()));
            ps.setDouble(4, med.getPrice());
            ps.setInt(5, med.getQuantity());
            ps.setString(6, med.getBarcode());
            ps.setInt(7, med.getId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete medicine
    public boolean deleteMedicine(int medId) {
        String sql = "DELETE FROM Medicine WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, medId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get medicine by ID
    public Medicine getMedicineById(int id) {
        String sql = "SELECT * FROM Medicine WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Medicine(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch_no"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("barcode")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get medicine by barcode
    public Medicine getMedicineByBarcode(String barcode) {
        String sql = "SELECT * FROM Medicine WHERE barcode=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, barcode);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Medicine(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch_no"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("barcode")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Get all medicines
    public List<Medicine> getAllMedicines() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM Medicine";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new Medicine(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch_no"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("barcode")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get low stock medicines
    public List<Medicine> getLowStock(int threshold) {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM Medicine WHERE quantity < ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, threshold);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Medicine(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch_no"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("barcode")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get expired medicines
    public List<Medicine> getExpiredMedicines() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM Medicine WHERE expiry_date < CURDATE()";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new Medicine(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch_no"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("barcode")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}


package com.bill;

import com.hospital.jdbc.Credentials;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillRepo {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(Credentials.url, Credentials.userName, Credentials.pass);
    }

    public void add(Bill bill) {
        String sql = "INSERT INTO bills(appointment_id, amount, paid) VALUES (?,?,FALSE)";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, bill.getAppointmentId());
            ps.setDouble(2, bill.getAmount());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Bill> getAll() {
        String sql = "SELECT * FROM bills";
        List<Bill> list = new ArrayList<>();
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Bill(
                        rs.getInt("bill_id"),
                        rs.getInt("appointment_id"),
                        rs.getDouble("amount"),
                        rs.getBoolean("paid")));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Bill getById(int id) {
        String sql = "SELECT * FROM bills WHERE bill_id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Bill(
                            rs.getInt("bill_id"),
                            rs.getInt("appointment_id"),
                            rs.getDouble("amount"),
                            rs.getBoolean("paid"));
                }
                throw new BillNotFoundException("No bill found with id : " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void markPaid(int id) {
        String sql = "UPDATE bills SET paid = TRUE WHERE bill_id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new BillNotFoundException("No bill found with id : " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

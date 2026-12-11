package com.hospital.appointment;

import com.hospital.jdbc.Credentials;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepo {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(Credentials.url, Credentials.userName, Credentials.pass);
    }

    public void add(Appointment a) {
        String sql = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?,?,?)";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, Date.valueOf(a.getDate()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Appointment> getAll() {
        String sql = "SELECT * FROM appointments";
        List<Appointment> list = new ArrayList<>();
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("appointment_id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getDate("appointment_date").toString()));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Appointment getById(int id) {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Appointment(
                            rs.getInt("appointment_id"),
                            rs.getInt("patient_id"),
                            rs.getInt("doctor_id"),
                            rs.getDate("appointment_date").toString());
                }
                throw new AppointmentNotFoundException("No appointment found with id : " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Appointment a) {
        String sql = "UPDATE appointments SET appointment_date = ? WHERE appointment_id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(a.getDate()));
            ps.setInt(2, a.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new AppointmentNotFoundException("No appointment found with id : " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

package com.hospital.patient;

import com.hospital.jdbc.Credentials;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientRepo {
    public void add(Patient patient){
        String sql = "INSERT INTO patients(patient_name,patient_contact) VALUES (?,?)";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, patient.getName());
            ps.setString(2,patient.getContactNo());

            int rowsAffected = ps.executeUpdate();

            if(rowsAffected >= 1){
                System.out.println("Operation Successful");
            } else {
                System.out.println("Error");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Patient> getAll(){
        String sql = "SELECT * FROM patients;";
        List<Patient> list = new ArrayList<>();
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs  = ps.executeQuery();

            while(rs.next()){
                list.add(new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("patient_name"),
                        rs.getString("patient_contact")
                ));
            }

            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Patient getPatientById(int id) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?;";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);

            ResultSet rs  = ps.executeQuery();

            if(rs.next()){
                return (new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("patient_name"),
                        rs.getString("patient_contact")
                ));
            }
            else{
                throw new PatientNotFoundException("no patient found with id :"+id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Patient patient) {
        String sql = "UPDATE  patients set patient_name = ? , patient_contact = ? WHERE patient_id = ?";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, patient.getName());
            ps.setString(2,patient.getContactNo());
            ps.setInt(3,patient.getId());

            int rowsAffected = ps.executeUpdate();

            if(rowsAffected >= 1){
                System.out.println("Operation Successful");
            } else {
                System.out.println("Error");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);

            int rowsAffected = ps.executeUpdate();

            if(rowsAffected >= 1){
                System.out.println("Operation Successful");
            } else {
                System.out.println("Error");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

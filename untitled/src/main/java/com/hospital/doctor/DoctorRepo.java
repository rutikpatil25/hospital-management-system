package com.hospital.doctor;


import com.hospital.jdbc.Credentials;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepo {
    public void add(Doctor doctor){
        String sql = "INSERT INTO doctors(doctor_name,specialization) VALUES (?,?)";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, doctor.getName());
            ps.setString(2,doctor.getSpecialization());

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

    public List<Doctor> getAll(){
        String sql = "SELECT * FROM doctors;";
        List<Doctor> list = new ArrayList<>();
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs  = ps.executeQuery();

            while(rs.next()){
                list.add(new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("doctor_name"),
                        rs.getString("specialization")
                ));
            }

            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Doctor getDoctorById(int id) {
        String sql = "SELECT * FROM doctors WHERE doctor_id = ?;";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);

            ResultSet rs  = ps.executeQuery();

            if(rs.next()){
                return (new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("doctor_name"),
                        rs.getString("specialization")
                ));
            }
            else{
                throw new DoctorNotFoundException("no doctor found with id :"+id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void update(Doctor doctor) {
        String sql = "UPDATE  doctors set doctor_name = ? , specialization = ? WHERE doctor_id = ?";
        try{
            Connection connection = DriverManager.getConnection(Credentials.url,Credentials.userName,Credentials.pass);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, doctor.getName());
            ps.setString(2,doctor.getSpecialization());
            ps.setInt(3,doctor.getId());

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
        String sql = "DELETE FROM doctors WHERE doctor_id = ?";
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

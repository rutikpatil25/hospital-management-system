package com.hospital.appointment;

import java.util.List;

public class AppointmentService {

    private final AppointmentRepo repo;

    public AppointmentService(AppointmentRepo repo) {
        this.repo = repo;
    }

    public void bookAppointment(int patientId, int doctorId, String date) {
        repo.add(new Appointment(patientId, doctorId, date));
        System.out.println("Appointment booked successfully");
    }

    public void cancelAppointment(int id) {
        repo.delete(id);
        System.out.println("Appointment cancelled successfully");
    }

    public void showAllAppointments() {
        List<Appointment> list = repo.getAll();
        if (list.isEmpty()) {
            System.out.println("No appointments found");
            return;
        }
        list.forEach(System.out::println);
    }

    public void getAppointmentById(int id) {
        System.out.println(repo.getById(id));
    }

    public void rescheduleAppointment(int id, String newDate) {
        Appointment a = repo.getById(id);
        a.setDate(newDate);
        repo.update(a);
        System.out.println("Appointment updated successfully");
    }
}

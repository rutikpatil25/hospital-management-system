package com.hospital.appointment;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private String date; // format: yyyy-MM-dd

    public Appointment(int patientId, int doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public Appointment(int id, int patientId, int doctorId, String date) {
        this(patientId, doctorId, date);
        this.id = id;
    }

    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return "Appointment{id=" + id + ", patientId=" + patientId +
                ", doctorId=" + doctorId + ", date=" + date + '}';
    }
}

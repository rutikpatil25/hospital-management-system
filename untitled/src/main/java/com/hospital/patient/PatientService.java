package com.hospital.patient;

import java.util.List;

public class PatientService {
    private final PatientRepo repo;

    public PatientService(PatientRepo repo) {
        this.repo = repo;
    }

    public void register(String userName, String contact){
        Patient patient = new Patient(userName,contact);
        repo.add(patient);
        System.out.println("User registered successfully");
    }

    public void showPatientRecord(){
        List<Patient> patientList = repo.getAll();

        patientList.forEach(System.out::println);
    }

    public void getPatientById(int id) {
        Patient patient = repo.getPatientById(id);
        System.out.println(patient);
    }

    public void updatePatientById(int id, String name, String contact){

        Patient existingPatient = repo.getPatientById(id);
        existingPatient.setName(name);
        existingPatient.setContactNo(contact);

        repo.update(existingPatient);
        System.out.println("Patient Details updated successfully");
    }

    public void delete(int id){
        repo.delete(id);
    }
}

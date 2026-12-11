package com.hospital.doctor;


import java.util.List;

public class DoctorService {
    private final DoctorRepo repo;

    public DoctorService(DoctorRepo repo) {
        this.repo = repo;
    }

    public void addDoctor(String userName, String specialization){
        Doctor doctor = new Doctor(userName,specialization);
        repo.add(doctor);
        System.out.println("User registered successfully");
    }

    public void showDoctors(){
        List<Doctor> doctorList = repo.getAll();

        doctorList.forEach(System.out::println);
    }

    public void getDoctorBySpecialization(String specialization) {
        List<Doctor> doctorList = repo.getAll();
        Doctor doc = doctorList.stream()
                        .filter(d -> d.getSpecialization().equals(specialization))
                                .findFirst()
                .orElseThrow( () ->
                        new DoctorNotFoundException("No doctor found with specialization : "+specialization)
                );
        System.out.println(doc);
    }

    public void updateDoctorById(int id, String name, String specialization){

        Doctor existingDoctor = repo.getDoctorById(id);
        existingDoctor.setName(name);
        existingDoctor.setSpecialization(specialization);

        repo.update(existingDoctor);
        System.out.println("Doctor Details updated successfully");
    }

    public void delete(int id){
        repo.delete(id);
    }
}

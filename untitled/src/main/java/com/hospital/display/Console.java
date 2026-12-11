package com.hospital.display;

import com.bill.BillRepo;
import com.bill.BillingService;
import com.hospital.appointment.AppointmentRepo;
import com.hospital.appointment.AppointmentService;
import com.hospital.doctor.DoctorRepo;
import com.hospital.doctor.DoctorService;
import com.hospital.patient.PatientRepo;
import com.hospital.patient.PatientService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Console {
    public static void display() {
        Scanner sc = new Scanner(System.in);

        PatientRepo patientRepo = new PatientRepo();
        PatientService patientService = new PatientService(patientRepo);
        DoctorRepo doctorRepo = new DoctorRepo();
        DoctorService doctorService = new DoctorService(doctorRepo);
        AppointmentRepo appointmentRepo = new AppointmentRepo();
        AppointmentService appointmentService = new AppointmentService(appointmentRepo);
        BillingService billingService = new BillingService(new BillRepo());

        while(true) {
            try {
                System.out.println("\nOperations");
                System.out.println("1.Patient\n2.Doctor\n3.Appointment\n4.Billing\n5.Exit");
                System.out.print("[input]>>");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> patientOperations(sc, patientService);
                    case 2 -> doctorOperations(sc, doctorService);
                    case 3 -> appointmentOperations(sc, appointmentService);
                    case 4 -> billingOperations(sc, billingService);
                    case 5 -> System.exit(0);
                    default -> System.out.println("Invalid choice");
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Please enter a valid number");
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void patientOperations(Scanner sc,PatientService patientService){
        System.out.println("\nOperations\n1.Register new patient\n2.Show all patients\n3.Get patient\n4.Update\n5.Delete\n6.Shut Down");
        System.out.print("[input]>>");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> registrationDetails(sc, patientService);
            case 2 -> patientService.showPatientRecord();
            case 3 -> getPatient(sc, patientService);
            case 4 -> updatePatientDetails(sc, patientService);
            case 5 -> deletePatient(sc, patientService);
            case 6 -> System.exit(0);
            default -> System.out.println("Invalid choice");
        }
    }
    private static void registrationDetails(Scanner sc, PatientService service){
        System.out.println("\nRegistering for new Patient");
        System.out.print("[Patient Name]>>");
        String name = sc.nextLine();
        System.out.print("[Patient Contact]>>");
        String contact = sc.nextLine();

        service.register(name, contact);
    }

    private static void getPatient(Scanner sc, PatientService service){
        System.out.println("<<Fetching Patient Details>>");
        System.out.print("[Patient Id]>>");
        int id = sc.nextInt(); sc.nextLine();

        service.getPatientById(id);
    }

    private static void updatePatientDetails(Scanner sc, PatientService service){
        System.out.println("<<Updating Patient Details>>");
        System.out.print("[Patient Id]>>");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("[Patient Name]>>");
        String name = sc.nextLine();
        System.out.print("[Patient Contact]>>");
        String contact = sc.nextLine();

        service.updatePatientById(id, name, contact);
    }

    private static void deletePatient(Scanner sc, PatientService service){
        System.out.println("<<Deleting Patient Details>>");
        System.out.print("[Patient Id]>>");
        int id = sc.nextInt(); sc.nextLine();

        service.delete(id);
    }

    private static void doctorOperations(Scanner sc, DoctorService service){
        System.out.println("\nOperations\n1.Add new doctor\n2.Show all doctors\n3.Get doctor\n4.Update doctor details \n5.Remove doctor\n6.Shut Down");
        System.out.print("[input]>>");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> addNewDoc(sc, service);
            case 2 -> service.showDoctors();
            case 3 -> getDoctor(sc, service);
            case 4 -> updateDoctorDetails(sc, service);
            case 5 -> deleteDoctor(sc, service);
            case 6 -> System.exit(0);
            default -> System.out.println("Invalid choice");
        }
    }

    private static void addNewDoc(Scanner sc, DoctorService service){
        System.out.println("<<Adding new doctor>>");

        System.out.print("[Doctor name]>>");
        String name = sc.nextLine();
        System.out.print("[Doctor specialization]>>");
        String specialization = sc.nextLine();

        service.addDoctor(name, specialization);
        System.out.println("[Doctor added successfully]");
    }
    private static void getDoctor(Scanner sc, DoctorService service){
        System.out.println("<<Fetching Doctor Details>>");
        System.out.print("[Enter doctor specialization]>>");
        String specialization = sc.nextLine();
        service.getDoctorBySpecialization(specialization);
    }
    private static void updateDoctorDetails(Scanner sc, DoctorService service){
        System.out.println("<<Updating Doctor Details>>");
        System.out.print("[Doctor Id]>>");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("[Doctor Name]>>");
        String name = sc.nextLine();
        System.out.print("[Doctor specialization]>>");
        String specialization = sc.nextLine();

        service.updateDoctorById(id, name, specialization);
    }
    private static void deleteDoctor(Scanner sc, DoctorService service){
        System.out.println("<<Deleting Doctor Details>>");
        System.out.print("[Doctor Id]>>");
        int id = sc.nextInt(); sc.nextLine();

        service.delete(id);
    }

    private static void appointmentOperations(Scanner sc, AppointmentService service){
        System.out.println("\n<<Appointment Operations>>");
        System.out.println("1.Book Appointment\n2.Cancel Appointment\n3.Show all appointments\n4.Get appointment\n5.Reschedule appointment\n6.Back");
        System.out.print("[input]>>");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.print("[Patient Id]>>");
                int patientId = sc.nextInt(); sc.nextLine();
                System.out.print("[Doctor Id]>>");
                int doctorId = sc.nextInt(); sc.nextLine();
                System.out.print("[Date (yyyy-MM-dd)]>>");
                String date = sc.nextLine();
                service.bookAppointment(patientId, doctorId, date);
            }
            case 2 -> {
                System.out.print("[Appointment Id]>>");
                int id = sc.nextInt(); sc.nextLine();
                service.cancelAppointment(id);
            }
            case 3 -> service.showAllAppointments();
            case 4 -> {
                System.out.print("[Appointment Id]>>");
                int id = sc.nextInt(); sc.nextLine();
                service.getAppointmentById(id);
            }
            case 5 -> {
                System.out.print("[Appointment Id]>>");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("[New Date (yyyy-MM-dd)]>>");
                String date = sc.nextLine();
                service.rescheduleAppointment(id, date);
            }
            case 6 -> { }
            default -> System.out.println("Invalid choice");
        }
    }

    private static void billingOperations(Scanner sc, BillingService service){
        System.out.println("\n<<Billing Operations>>");
        System.out.println("1.Generate bill\n2.Show all bills\n3.Get bill\n4.Pay bill\n5.Back");
        System.out.print("[input]>>");
        int choice = sc.nextInt(); sc.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.print("[Appointment Id]>>");
                int appointmentId = sc.nextInt(); sc.nextLine();
                System.out.print("[Amount]>>");
                double amount = sc.nextDouble(); sc.nextLine();
                service.generateBill(appointmentId, amount);
            }
            case 2 -> service.showAllBills();
            case 3 -> {
                System.out.print("[Bill Id]>>");
                int id = sc.nextInt(); sc.nextLine();
                service.getBillById(id);
            }
            case 4 -> {
                System.out.print("[Bill Id]>>");
                int id = sc.nextInt(); sc.nextLine();
                service.payBill(id);
            }
            case 5 -> { }
            default -> System.out.println("Invalid choice");
        }
    }
}

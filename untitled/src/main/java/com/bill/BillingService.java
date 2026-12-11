package com.bill;

import java.util.List;

public class BillingService {

    private final BillRepo repo;

    public BillingService(BillRepo repo) {
        this.repo = repo;
    }

    public void generateBill(int appointmentId, double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0");
            return;
        }
        repo.add(new Bill(appointmentId, amount));
        System.out.println("Bill generated successfully");
    }

    public void showAllBills() {
        List<Bill> list = repo.getAll();
        if (list.isEmpty()) {
            System.out.println("No bills found");
            return;
        }
        list.forEach(System.out::println);
    }

    public void getBillById(int id) {
        System.out.println(repo.getById(id));
    }

    public void payBill(int id) {
        Bill bill = repo.getById(id);
        if (bill.isPaid()) {
            System.out.println("Bill is already paid");
            return;
        }
        repo.markPaid(id);
        System.out.println("Payment recorded successfully");
    }
}

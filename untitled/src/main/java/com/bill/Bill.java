package com.bill;

public class Bill {
    private int id;
    private int appointmentId;
    private double amount;
    private boolean paid;

    public Bill(int appointmentId, double amount) {
        this.appointmentId = appointmentId;
        this.amount = amount;
    }

    public Bill(int id, int appointmentId, double amount, boolean paid) {
        this(appointmentId, amount);
        this.id = id;
        this.paid = paid;
    }

    public int getId() { return id; }
    public int getAppointmentId() { return appointmentId; }
    public double getAmount() { return amount; }
    public boolean isPaid() { return paid; }

    @Override
    public String toString() {
        return "Bill{id=" + id + ", appointmentId=" + appointmentId +
                ", amount=" + amount + ", paid=" + paid + '}';
    }
}

package com.codegnan.dto;

public class MetroPass {

    private int passId;
    private String passengerName;
    private String passType;
    private double amount;

    public MetroPass() {}

    public MetroPass(int passId, String passengerName,
                     String passType, double amount) {
        this.passId = passId;
        this.passengerName = passengerName;
        this.passType = passType;
        this.amount = amount;
    }

    public int getPassId() { return passId; }
    public String getPassengerName() { return passengerName; }
    public String getPassType() { return passType; }
    public double getAmount() { return amount; }
}
package com.pluralsight;

public class Employee {
    // field members
    private int employeeId;
    private String name;
    private Double hoursWorked;
    private Double payRate;

//    Constructor
    public Employee(int employeeId, String name, Double hoursWorked, Double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }
    // Getters & setters
    public int getEmployeeId() {
        return employeeId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(Double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public Double getPayRate() {
        return payRate;
    }

    public void setPayRate(Double payRate) {
        this.payRate = payRate;
    }

    // getGrossPay() Method
    public double getGrossPay(){
        double grossPay = this.hoursWorked * this.payRate;
        return grossPay;
    }


}

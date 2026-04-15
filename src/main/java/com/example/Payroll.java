package com.example;

public class Payroll {

    public double calculateSalary(double basic) {
        double hra = basic * 0.2;
        double da = basic * 0.1;
        double tax = basic * 0.05;

        return basic + hra + da - tax;
    }

    public static void main(String[] args) {
        Payroll p = new Payroll();
        System.out.println("Net Salary: " + p.calculateSalary(10000));
    }
}
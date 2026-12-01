package com.mycompany.ooprproj1;

abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    public double getFixedPay() {
        return fixedPay;
    }

    public void setFixedPay(double fixedPay) {
        if (fixedPay >= 0) {
            this.fixedPay = fixedPay;
        }
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked >= 0) {
            this.hoursWorked = hoursWorked;
        }
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate >= 0) {
            this.hourlyRate = hourlyRate;
        }
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee emp1 = new SalariedEmployee("E101", "Ana", 15000.00);
        Employee emp2 = new HourlyEmployee("E102", "Ben", 20, 200);

        System.out.printf("%s | %s | PHP %,.2f%n", 
                emp1.getEmployeeId(), emp1.getName(), emp1.calculatePay());

        HourlyEmployee hourly = (HourlyEmployee) emp2;
        System.out.printf("%s | %s | PHP %,.2f (%.0f hours at PHP %.0f per hour)%n", 
                emp2.getEmployeeId(), emp2.getName(), emp2.calculatePay(),
                hourly.getHoursWorked(), hourly.getHourlyRate());
    }
}

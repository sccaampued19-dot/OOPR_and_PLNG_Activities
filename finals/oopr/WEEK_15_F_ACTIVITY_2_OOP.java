package com.mycompany.oopr_finals;
import java.util.Scanner;

public class WEEK_15_F_ACTIVITY_2_OOP {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
    
        do {
            System.out.println("\n===== OOP =====");
            String[] menu = {
                "Animal Sound Simulator", "Area Calculator",
                "Employee Pay Calculator", "Delivery Fee Calculator",
                "Student Grade Calculator", "Vehicle Rental Billing System",
                "Bank Account Withdrawal Simulator", "Library Late Fee System",
                "Online Store Checkout System", "Campus Utility Billing System"
            };

            for (int i = 0; i < menu.length; i++)
                System.out.println((i + 1) + ". " + menu[i]);

            System.out.println("0. Exit");
            System.out.print("Choose a program: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> animal();
                case 2 -> area();
                case 3 -> employee();
                case 4 -> delivery();
                case 5 -> student();
                case 6 -> rental();
                case 7 -> bank();
                case 8 -> library();
                case 9 -> checkout();
                case 10 -> utility();
                case 0 -> System.out.println("Thank you. See you next time!");
            }
        } while (choice != 0);
    }   

    // 1. ANIMAL SOUND SIMULATOR
    abstract static class Animal {
        private String name;
        Animal(String name) { this.name = name; }
        String getName() { return name; }
        abstract String sound();
    }

    static class Dog extends Animal {
        Dog(String name) { super(name); }
        String sound() { return "Bark"; }
    }

    static class Cat extends Animal {
        Cat(String name) { super(name); }
        String sound() { return "Meow"; }
    }

    static void animal() {
        System.out.print("Enter dog name: ");
        Animal dog = new Dog(scanner.next());
        System.out.print("Enter cat name: ");
        Animal cat = new Cat(scanner.next());

        System.out.println(dog.getName() + ": " + dog.sound());
        System.out.println(cat.getName() + ": " + cat.sound());
    }

    // 2. AREA CALCULATOR
    abstract static class Shape {
        abstract double area();
    }

    static class Rectangle extends Shape {
        double length, width;
        Rectangle(double l, double w) { length = l; width = w; }
        double area() { return length * width; }
    }

    static class Circle extends Shape {
        double radius;
        Circle(double r) { radius = r; }
        double area() { return Math.PI * radius * radius; }
    }

    static void area() {
        System.out.print("Enter rectangle length: ");
        double l = scanner.nextDouble();
        System.out.print("Enter rectangle width: ");
        double w = scanner.nextDouble();
        System.out.print("Enter circle radius: ");
        double r = scanner.nextDouble();

        Shape rectangle = new Rectangle(l, w);
        Shape circle = new Circle(r);

        System.out.printf("\nRectangle Area: %.2f%n", rectangle.area());
        System.out.printf("Circle Area: %.2f%n", circle.area());
    }

    // 3. EMPLOYEE PAY CALCULATOR
    abstract static class Employee {
        private String id, name;
        Employee(String id, String name) {
            this.id = id;
            this.name = name;
        }
        String getId() { return id; }
        String getName() { return name; }
        abstract double pay();
    }

    static class SalariedEmployee extends Employee {
        double salary;
        SalariedEmployee(String id, String name, double salary) {
            super(id, name);
            this.salary = salary;
        }
        double pay() { return salary; }
    }

    static class HourlyEmployee extends Employee {
        double hours, rate;
        HourlyEmployee(String id, String name, double hours, double rate) {
            super(id, name);
            this.hours = hours;
            this.rate = rate;
        }
        double pay() { return hours * rate; }
    }

    static void employee() {
        System.out.print("Enter employee ID: ");
        String id = scanner.next();
        System.out.print("Enter employee name: ");
        String name = scanner.next();

        System.out.println("1. Salaried Employee\n2. Hourly Employee");
        System.out.print("Choose employee type: ");
        int choice = scanner.nextInt();

        Employee emp;
        if (choice == 1) {
            System.out.print("Enter fixed salary: ");
            emp = new SalariedEmployee(id, name, scanner.nextDouble());
        } else if (choice == 2) {
            System.out.print("Enter hours worked: ");
            double hours = scanner.nextDouble();
            System.out.print("Enter hourly rate: ");
            emp = new HourlyEmployee(id, name, hours, scanner.nextDouble());
        } else {
            System.out.println("Invalid employee type.");
            return;
        }

        System.out.println("\nEmployee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.printf("Total Pay: PHP %,.2f%n", emp.pay());
    }

    // 4. DELIVERY FEE CALCULATOR
    abstract static class Delivery {
        private String tracking;
        Delivery(String tracking) { this.tracking = tracking; }
        String getTracking() { return tracking; }
        abstract double fee();
    }

    static class StandardDelivery extends Delivery {
        double base;
        StandardDelivery(String tracking, double base) {
            super(tracking);
            this.base = base;
        }
        double fee() { return base; }
    }

    static class ExpressDelivery extends Delivery {
        double base, surcharge;
        ExpressDelivery(String tracking, double base, double surcharge) {
            super(tracking);
            this.base = base;
            this.surcharge = surcharge;
        }
        double fee() { return base + surcharge; }
    }

    static void delivery() {
        System.out.print("Enter tracking number: ");
        String tracking = scanner.next();
        System.out.print("Enter base delivery fee: ");
        double base = scanner.nextDouble();

        System.out.println("1. Standard Delivery\n2. Express Delivery");
        System.out.print("Choose delivery type: ");
        int choice = scanner.nextInt();

        Delivery deli;
        if (choice == 1)
            deli = new StandardDelivery(tracking, base);
        else if (choice == 2) {
            System.out.print("Enter express surcharge: ");
            deli = new ExpressDelivery(tracking, base, scanner.nextDouble());
        } else {
            System.out.println("Invalid delivery type.");
            return;
        }

        System.out.println("\nTracking Number: " + deli.getTracking());
        System.out.printf("Total Delivery Fee: PHP %.2f%n", deli.fee());
    }

    // 5. STUDENT GRADE CALCULATOR
    abstract static class Student {
        private String id, name;
        Student(String id, String name) {
            this.id = id;
            this.name = name;
        }
        String getId() { return id; }
        String getName() { return name; }
        abstract double grade();
    }

    static class LectureStudent extends Student {
        double quiz, exam;
        LectureStudent(String id, String name, double quiz, double exam) {
            super(id, name);
            this.quiz = quiz;
            this.exam = exam;
        }
        double grade() { return quiz * .40 + exam * .60; }
    }

    static class LabStudent extends Student {
        double activity, practical;
        LabStudent(String id, String name, double activity, double practical) {
            super(id, name);
            this.activity = activity;
            this.practical = practical;
        }
        double grade() { return activity * .50 + practical * .50; }
    }

    static void student() {
        System.out.print("Enter student ID: ");
        String id = scanner.next();
        System.out.print("Enter student name: ");
        String name = scanner.next();

        System.out.println("1. Lecture Student\n2. Laboratory Student");
        System.out.print("Choose student type: ");
        int choice = scanner.nextInt();

        Student student;
        if (choice == 1) {
            System.out.print("Enter quiz score: ");
            double quiz = scanner.nextDouble();
            System.out.print("Enter exam score: ");
            student = new LectureStudent(id, name, quiz, scanner.nextDouble());
        } else if (choice == 2) {
            System.out.print("Enter activity score: ");
            double activity = scanner.nextDouble();
            System.out.print("Enter practical score: ");
            student = new LabStudent(id, name, activity, scanner.nextDouble());
        } else {
            System.out.println("Invalid student type.");
            return;
        }

        System.out.println("\nStudent ID: " + student.getId());
        System.out.println("Student Name: " + student.getName());
        System.out.printf("Final Grade: %.2f%n", student.grade());
    }

    // 6. VEHICLE RENTAL BILLING
    abstract static class RentalVehicle {
        private String plate;
        private int days;
        RentalVehicle(String plate, int days) {
            if (days < 1) throw new IllegalArgumentException("Days must be at least 1.");
            this.plate = plate;
            this.days = days;
        }
        String getPlate() { return plate; }
        int getDays() { return days; }
        abstract double cost();
    }

    static class Car extends RentalVehicle {
        Car(String p, int d) { super(p, d); }
        double cost() { return 1500 * getDays(); }
    }

    static class Motorcycle extends RentalVehicle {
        Motorcycle(String p, int d) { super(p, d); }
        double cost() {
            double total = 600 * getDays();
            return getDays() >= 3 ? total * .90 : total;
        }
    }

    static class Van extends RentalVehicle {
        Van(String p, int d) { super(p, d); }
        double cost() { return 2000 * getDays() + 500; }
    }

    static void rental() {
        System.out.print("Enter plate number: ");
        String plate = scanner.next();
        System.out.print("Enter rental days: ");
        int days = scanner.nextInt();

        System.out.println("1. Car\n2. Motorcycle\n3. Van");
        System.out.print("Choose vehicle: ");
        int choice = scanner.nextInt();

        RentalVehicle vehicle;
        if (choice == 1) vehicle = new Car(plate, days);
        else if (choice == 2) vehicle = new Motorcycle(plate, days);
        else if (choice == 3) vehicle = new Van(plate, days);
        else {
            System.out.println("Invalid vehicle type.");
            return;
        }

        System.out.println("\nPlate Number: " + vehicle.getPlate());
        System.out.println("Rental Days: " + vehicle.getDays());
        System.out.printf("Total Rental Cost: PHP %,.2f%n", vehicle.cost());
    }

    // 7. BANK WITHDRAWAL SIMULATOR
    abstract static class BankAccount {
        private String account;
        private double balance;
        BankAccount(String account, double balance) {
            if (balance < 0) throw new IllegalArgumentException("Invalid balance.");
            this.account = account;
            this.balance = balance;
        }
        String getAccount() { return account; }
        double getBalance() { return balance; }
        protected boolean debit(double amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount;
            return true;
        }
        abstract boolean withdraw(double amount);
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(String a, double b) { super(a, b); }
        boolean withdraw(double amount) {
            return amount > 0 && getBalance() - amount >= 500 && debit(amount);
        }
    }

    static class CheckingAccount extends BankAccount {
        CheckingAccount(String a, double b) { super(a, b); }
        boolean withdraw(double amount) {
            return amount > 0 && debit(amount + 20);
        }
    }

    static void bank() {
        System.out.print("Enter account number: ");
        String account = scanner.next();
        System.out.print("Enter opening balance: ");
        double balance = scanner.nextDouble();

        System.out.println("1. Savings Account\n2. Checking Account");
        System.out.print("Choose account type: ");
        int choice = scanner.nextInt();

        BankAccount bank;
        if (choice == 1) bank = new SavingsAccount(account, balance);
        else if (choice == 2) bank = new CheckingAccount(account, balance);
        else {
            System.out.println("Invalid account type.");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        boolean success = bank.withdraw(scanner.nextDouble());

        System.out.println("\nAccount Number: " + bank.getAccount());
        System.out.println(success ? "Withdrawal successful!" : "Withdrawal rejected!");
        System.out.printf("Remaining Balance: PHP %,.2f%n", bank.getBalance());
    }

    // 8. LIBRARY LATE FEE SYSTEM
    abstract static class LibraryItem {
        private String id, title;
        private int days;
        LibraryItem(String id, String title, int days) {
            if (days < 0) throw new IllegalArgumentException("Days cannot be negative.");
            this.id = id;
            this.title = title;
            this.days = days;
        }
        String getId() { return id; }
        String getTitle() { return title; }
        int getDays() { return days; }
        abstract double fee();
    }

    static class Book extends LibraryItem {
        Book(String i, String t, int d) { super(i, t, d); }
        double fee() { return getDays() * 5; }
    }

    static class Magazine extends LibraryItem {
        Magazine(String i, String t, int d) { super(i, t, d); }
        double fee() { return Math.min(getDays() * 3, 30); }
    }

    static class DVD extends LibraryItem {
        DVD(String i, String t, int d) { super(i, t, d); }
        double fee() { return getDays() * 10; }
    }

    static void library() {
        System.out.print("Enter item ID: ");
        String id = scanner.next();
        System.out.print("Enter item title: ");
        String title = scanner.next();
        System.out.print("Enter days overdue: ");
        int days = scanner.nextInt();

        System.out.println("1. Book\n2. Magazine\n3. DVD");
        System.out.print("Choose item type: ");
        int choice = scanner.nextInt();

        LibraryItem item;
        if (choice == 1) item = new Book(id, title, days);
        else if (choice == 2) item = new Magazine(id, title, days);
        else if (choice == 3) item = new DVD(id, title, days);
        else {
            System.out.println("Invalid item type.");
            return;
        }

        System.out.println("\nItem ID: " + item.getId());
        System.out.println("Title: " + item.getTitle());
        System.out.println("Days Overdue: " + item.getDays());
        System.out.printf("Late Fee: PHP %.2f%n", item.fee());
    }

    // 9. ONLINE STORE CHECKOUT
    abstract static class Product {
        private String name;
        private double price;
        private int quantity;
        Product(String name, double price, int quantity) {
            if (price < 0 || quantity < 1)
                throw new IllegalArgumentException("Invalid price or quantity.");
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
        String getName() { return name; }
        double getPrice() { return price; }
        int getQuantity() { return quantity; }
        double subtotal() { return price * quantity; }
        abstract double total();
    }

    static class RegularProduct extends Product {
        RegularProduct(String n, double p, int q) { super(n, p, q); }
        double total() { return subtotal(); }
    }

    static class DiscountedProduct extends Product {
        double discount;
        DiscountedProduct(String n, double p, int q, double d) {
            super(n, p, q);
            if (d < 0 || d > 100) throw new IllegalArgumentException("Invalid discount.");
            discount = d;
        }
        double total() { return subtotal() * (1 - discount / 100); }
    }

    static class BundleProduct extends Product {
        BundleProduct(String n, double p, int q) { super(n, p, q); }
        double total() {
            return ((getQuantity() / 3) * 2 + getQuantity() % 3) * getPrice();
        }
    }

    static void checkout() {
        System.out.print("Enter product name: ");
        String name = scanner.next();
        System.out.print("Enter unit price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();

        System.out.println("1. Regular Product\n2. Discounted Product");
        System.out.println("3. Bundle Product (Buy 2, Get 1 Free)");
        System.out.print("Choose product type: ");
        int choice = scanner.nextInt();

        Product prod;
        if (choice == 1) prod = new RegularProduct(name, price, quantity);
        else if (choice == 2) {
            System.out.print("Enter discount percentage: ");
            prod = new DiscountedProduct(name, price, quantity, scanner.nextDouble());
        } else if (choice == 3) prod = new BundleProduct(name, price, quantity);
        else {
            System.out.println("Invalid product type.");
            return;
        }

        System.out.println("\nProduct: " + prod.getName());
        System.out.println("Quantity: " + prod.getQuantity());
        System.out.printf("Unit Price: PHP %.2f%n", prod.getPrice());
        System.out.printf("Subtotal: PHP %.2f%n", prod.total());
    }

    // 10. CAMPUS UTILITY BILLING
    abstract static class UtilityAccount {
        private String account, holder;
        UtilityAccount(String account, String holder) {
            this.account = account;
            this.holder = holder;
        }
        String getAccount() { return account; }
        String getHolder() { return holder; }
        abstract double bill();
    }

    static class ElectricityAccount extends UtilityAccount {
        double usage;
        ElectricityAccount(String a, String h, double u) {
            super(a, h);
            if (u < 0) throw new IllegalArgumentException("Invalid usage.");
            usage = u;
        }
        double bill() { return usage <= 100 ? usage * 10 : 1000 + (usage - 100) * 15; }
    }

    static class WaterAccount extends UtilityAccount {
        double usage;
        WaterAccount(String a, String h, double u) {
            super(a, h);
            if (u < 0) throw new IllegalArgumentException("Invalid usage.");
            usage = u;
        }
        double bill() { return usage <= 10 ? usage * 20 : 200 + (usage - 10) * 35; }
    }

    static class InternetAccount extends UtilityAccount {
        double usage;
        InternetAccount(String a, String h, double u) {
            super(a, h);
            if (u < 0) throw new IllegalArgumentException("Invalid usage.");
            usage = u;
        }
        double bill() { return usage <= 100 ? 999 : 999 + (usage - 100) * 10; }
    }

    static void utility() {
        System.out.print("Enter account number: ");
        String account = scanner.next();
        System.out.print("Enter account holder: ");
        String holder = scanner.next();

        System.out.println("1. Electricity\n2. Water\n3. Internet");
        System.out.print("Choose utility type: ");
        int choice = scanner.nextInt();

        UtilityAccount util;
        if (choice == 1) {
            System.out.print("Enter kWh used: ");
            util = new ElectricityAccount(account, holder, scanner.nextDouble());
        } else if (choice == 2) {
            System.out.print("Enter cubic meters used: ");
            util = new WaterAccount(account, holder, scanner.nextDouble());
        } else if (choice == 3) {
            System.out.print("Enter GB used: ");
            util = new InternetAccount(account, holder, scanner.nextDouble());
        } else {
            System.out.println("Invalid utility type.");
            return;
        }

        System.out.println("\nAccount Number: " + util.getAccount());
        System.out.println("Account Holder: " + util.getHolder());
        System.out.printf("Total Bill: PHP %,.2f%n", util.bill());
    }
}
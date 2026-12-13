package com.mycompany.oopr_finals;
import java.util.Scanner;

public class WEEK_14_F_ACTIVITY_1_Java_Array {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== JAVA ARRAY =====");
            String[] menu = {
                "Exam Score Statistics", "Store Stock Reorder Report",
                "Branch Sales Matrix", "Classroom Seat Booking",
                "Temperature Monitoring", "Shopping Cart and Checkout",
                "Warehouse Stock Transfers", "Student Performance Analyzer",
                "Consecutive Theater Reservations", "Weekly Inventory and Lost Sales"
            };

            for (int i = 0; i < menu.length; i++)
                System.out.println((i + 1) + ". " + menu[i]);

            System.out.println("0. Exit");
            choice = getNumber("Choose a program: ", 0, 10);

            switch (choice) {
                case 1 -> examScores();
                case 2 -> storeStock();
                case 3 -> branchSales();
                case 4 -> seatBooking();
                case 5 -> temperatures();
                case 6 -> shoppingCart();
                case 7 -> warehouse();
                case 8 -> studentPerformance();
                case 9 -> theater();
                case 10 -> weeklyInventory();
                case 0 -> System.out.println("Thank you. See you next time!");
            }
        } while (choice != 0);
    }

    static int getNumber(String message, int min, int max) {
        int number;
        do {
            System.out.print(message);
            number = scanner.nextInt();
            if (number < min || number > max)
                System.out.println("Enter a number from " + min + " to " + max + ".");
        } while (number < min || number > max);
        return number;
    }

    static int countAvailable(int[][] seats) {
        int count = 0;
        for (int[] row : seats)
            for (int seat : row)
                if (seat == 0) count++;
        return count;
    }

    static void showSeats(int[][] seats) {
        for (int[] row : seats) {
            for (int seat : row) System.out.print(seat + " ");
            System.out.println();
        }
    }

    // 1. EXAM SCORE STATISTICS
    static void examScores() {
        int n = getNumber("Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];
        int total = 0, highest = 0, lowest = 100, pass = 0;

        for (int i = 0; i < n; i++) {
            scores[i] = getNumber("Student " + (i + 1) + " score: ", 0, 100);
            total += scores[i];
            highest = Math.max(highest, scores[i]);
            lowest = Math.min(lowest, scores[i]);
            if (scores[i] >= 75) pass++;
        }

        System.out.printf("Average: %.2f%n", (double) total / n);
        System.out.println("Highest: " + highest + "\nLowest: " + lowest);
        System.out.println("Passed: " + pass + "\nFailed: " + (n - pass));
        System.out.print("Highest score achieved by student(s): ");
        for (int i = 0; i < n; i++)
            if (scores[i] == highest) System.out.print((i + 1) + " ");
        System.out.println();
    }

    // 2. STORE STOCK REORDER REPORT
    static void storeStock() {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2}, target = {20, 30, 20, 10};
        int totalStock = 0, totalOrder = 0;

        for (int i = 0; i < names.length; i++) {
            int stock = getNumber(names[i] + " stock: ", 0, 10000);
            totalStock += stock;

            if (stock <= reorder[i]) {
                int order = target[i] - stock;
                totalOrder += order;
                System.out.println(names[i] + " - Reorder " + order + " units.");
            } else System.out.println(names[i] + " - Stock is sufficient.");
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }

    // 3. BRANCH SALES MATRIX
    static void branchSales() {
        int[][] sales = new int[3][5];
        int[] branchTotal = new int[3];
        int grandTotal = 0, highest = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                sales[r][c] = getNumber("Branch " + (r + 1) + ", Day " + (c + 1) + ": ", 0, 1000000);
                branchTotal[r] += sales[r][c];
                grandTotal += sales[r][c];
            }
            highest = Math.max(highest, branchTotal[r]);
            System.out.println("Branch " + (r + 1) + " total: " + branchTotal[r]);
        }

        for (int c = 0; c < 5; c++) {
            int total = 0;
            for (int r = 0; r < 3; r++) total += sales[r][c];
            System.out.println("Day " + (c + 1) + " total: " + total);
        }

        System.out.println("Grand total: " + grandTotal);
        System.out.println("Highest branch total: " + highest);
        System.out.print("Branch(es): ");

        for (int r = 0; r < 3; r++)
            if (branchTotal[r] == highest) System.out.print((r + 1) + " ");
        System.out.println();
    }

    // 4. CLASSROOM SEAT BOOKING
    static void seatBooking() {
        int[][] seats = new int[4][5];
        int choice;

        do {
            System.out.println("\nSeats (0 = Available, 1 = Booked)");
            showSeats(seats);
            System.out.println("1. Book Seat\n2. Cancel Seat\n3. Display Seats\n0. Exit");
            choice = getNumber("Choose (0-3): ", 0, 3);

            if (choice == 1 || choice == 2) {
                int r = getNumber("Row (1-4): ", 1, 4) - 1;
                int c = getNumber("Column (1-5): ", 1, 5) - 1;

                if (seats[r][c] == (choice == 1 ? 0 : 1)) {
                    seats[r][c] = choice == 1 ? 1 : 0;
                    System.out.println(choice == 1 ? "Seat booked." : "Booking cancelled.");
                } else {
                    System.out.println(choice == 1 ? "Seat is already booked." : "Seat is already available.");
                }
            }

            if (choice != 0)
                System.out.println("Available seats: " + countAvailable(seats));

        } while (choice != 0);
    }

    // 5. TEMPERATURE MONITORING
    static void temperatures() {
        int[][] temp = new int[3][4];
        int highest = -20;

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 4; c++) {
                temp[r][c] = getNumber("Sensor " + (r + 1) + ", Period " + (c + 1) + ": ", -20, 60);
                highest = Math.max(highest, temp[r][c]);
            }

        for (int r = 0; r < 3; r++) {
            int total = 0;
            for (int c = 0; c < 4; c++) {
                total += temp[r][c];
                if (temp[r][c] > 35)
                    System.out.println("ALERT: Sensor " + (r + 1) + ", Period " + (c + 1) + " = " + temp[r][c]);
            }
            System.out.printf("Sensor %d average: %.2f%n", r + 1, total / 4.0);
        }

        System.out.println("Highest temperature: " + highest);
        System.out.print("Location(s): ");

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 4; c++)
                if (temp[r][c] == highest)
                    System.out.print("(Sensor " + (r + 1) + ", Period " + (c + 1) + ") ");
        System.out.println();
    }

    // 6. SHOPPING CART AND CHECKOUT
    static void shoppingCart() {
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] price = {350, 200, 20, 15}, stock = {10, 10, 20, 20};
        int[] cart = new int[4];
        int choice;
        boolean paid = false;

        do {
            System.out.println("\n1. Add item\n2. Remove quantity\n3. View cart\n4. Pay\n0. Cancel");
            choice = getNumber("Choose (0-4): ", 0, 4);

            if (choice == 1 || choice == 2) {
                for (int i = 0; i < 4; i++)
                    System.out.println((i + 1) + "- " + names[i] + " = PHP " + price[i] + " (Stock: " + stock[i] + ")");

                int item = getNumber("Select product (1-4): ", 1, 4) - 1;
                int qty = getNumber("Quantity: ", 1, 10000);

                if (choice == 1 && cart[item] + qty <= stock[item]) {
                    cart[item] += qty;
                    System.out.println("Item added.");
                } else if (choice == 2 && qty <= cart[item]) {
                    cart[item] -= qty;
                    System.out.println("Quantity removed.");
                } else System.out.println(choice == 1 ? "Not enough stock." : "Not enough items in cart.");

            } else if (choice == 3) {
                showCart(names, price, cart);

            } else if (choice == 4) {
                int subtotal = 0;
                for (int i = 0; i < 4; i++) subtotal += cart[i] * price[i];

                if (subtotal == 0) {
                    System.out.println("Cart is empty.");
                } else {
                    int discount = subtotal >= 1000 ? (int) (subtotal * 0.10 + 0.5) : 0;
                    int total = subtotal - discount;

                    System.out.println("Subtotal: PHP " + subtotal);
                    System.out.println("Discount: PHP " + discount);
                    System.out.println("Total: PHP " + total);

                    int cash = getNumber("Cash payment: PHP ", 0, 100000000);

                    if (cash >= total) {
                        for (int i = 0; i < 4; i++) {
                            stock[i] -= cart[i];
                            cart[i] = 0;
                        }
                        System.out.println("Payment successful.\nChange: PHP " + (cash - total));
                        paid = true;
                    } else System.out.println("Insufficient payment. Cart unchanged.");
                }
            }
        } while (choice != 0 && !paid);

        if (choice == 0 && !paid) System.out.println("Sale cancelled.");
    }

    static void showCart(String[] names, int[] price, int[] cart) {
        int subtotal = 0;
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + ": " + cart[i] + " * PHP " + price[i]);
            subtotal += cart[i] * price[i];
        }
        System.out.println("Subtotal: PHP " + subtotal);
    }

    // 7. WAREHOUSE STOCK TRANSFERS
    static void warehouse() {
        int[][] stock = {{20, 30, 40, 50}, {15, 25, 35, 45}, {10, 20, 30, 40}};
        int[][] history = new int[50][4];
        int count = 0, choice;

        do {
            System.out.println("\n1. Transfer stock\n2. Display stock\n3. Show history\n0. Exit");
            choice = getNumber("Choose (0-3): ", 0, 3);

            if (choice == 1) {
                int from = getNumber("Source warehouse (1-3): ", 1, 3) - 1;
                int to = getNumber("Destination warehouse (1-3): ", 1, 3) - 1;
                int p = getNumber("Product number (1-4): ", 1, 4) - 1;
                int qty = getNumber("Quantity: ", 1, 1000);

                if (from == to) System.out.println("Warehouses must be different.");
                else if (stock[from][p] < qty) System.out.println("Not enough stock.");
                else if (stock[to][p] + qty > 1000) System.out.println("Destination capacity exceeded.");
                else if (count == 50) System.out.println("Transfer history is full.");
                else {
                    stock[from][p] -= qty;
                    stock[to][p] += qty;
                    history[count++] = new int[]{from + 1, to + 1, p + 1, qty};
                    System.out.println("Transfer successful.");
                }

            } else if (choice == 2) {
                for (int r = 0; r < 3; r++) {
                    System.out.print("Warehouse " + (r + 1) + ": ");
                    for (int c = 0; c < 4; c++) System.out.print(stock[r][c] + " ");
                    System.out.println();
                }

                for (int c = 0; c < 4; c++) {
                    int total = 0;
                    for (int r = 0; r < 3; r++) total += stock[r][c];
                    System.out.println("Product " + (c + 1) + " total: " + total);
                }

            } else if (choice == 3) {
                for (int i = 0; i < count; i++)
                    System.out.println("From W" + history[i][0] + " to W" + history[i][1]
                        + ", Product " + history[i][2] + ", Quantity " + history[i][3]);
            }
        } while (choice != 0);
    }

    // 8. STUDENT PERFORMANCE ANALYZER
    static void studentPerformance() {
        int n = getNumber("Number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n], subjectAverage = new double[4];
        int[] order = new int[n];

        for (int r = 0; r < n; r++) {
            int total = 0;
            boolean qualified = true;

            for (int c = 0; c < 4; c++) {
                marks[r][c] = getNumber("Student " + (r + 1) + ", Subject " + (c + 1) + ": ", 0, 100);
                total += marks[r][c];
                subjectAverage[c] += marks[r][c];
                if (marks[r][c] < 60) qualified = false;
            }

            average[r] = total / 4.0;
            if (average[r] < 75) qualified = false;
            System.out.printf("Student %d average: %.2f - %s%n", r + 1, average[r],
                qualified ? "Qualified" : "Not Qualified");
            order[r] = r;
        }

        double lowest = Double.MAX_VALUE;
        for (int c = 0; c < 4; c++) {
            subjectAverage[c] /= n;
            lowest = Math.min(lowest, subjectAverage[c]);
        }

        System.out.println("Lowest subject average: " + lowest);
        for (int c = 0; c < 4; c++)
            if (subjectAverage[c] == lowest)
                System.out.println("Subject " + (c + 1) + " has the lowest average.");

        for (int i = 0; i < n - 1; i++)
            for (int j = i + 1; j < n; j++)
                if (average[order[j]] > average[order[i]]) {
                    int temp = order[i];
                    order[i] = order[j];
                    order[j] = temp;
                }

        System.out.println("Student rankings:");
        int rank = 1;

        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] != average[order[i - 1]]) rank = i + 1;
            System.out.printf("Rank %d - Student %d (%.2f)%n", rank, order[i] + 1, average[order[i]]);
        }
    }

    // 9. CONSECUTIVE THEATER RESERVATIONS
    static void theater() {
        int[][] seats = new int[5][8];
        int nextId = 1, choice;

        do {
            System.out.println("\n1. Book group\n2. Cancel booking\n3. Display seats\n0. Exit");
            choice = getNumber("Choose (0-3): ", 0, 3);

            if (choice == 1) {
                int group = getNumber("Group size (1-8): ", 1, 8);
                int row = -1, col = -1;

                for (int r = 0; r < 5 && row == -1; r++)
                    for (int c = 0; c <= 8 - group; c++) {
                        boolean free = true;
                        for (int k = 0; k < group; k++)
                            if (seats[r][c + k] != 0) free = false;

                        if (free) {
                            row = r;
                            col = c;
                            break;
                        }
                    }

                if (row == -1) System.out.println("No consecutive seats available.");
                else {
                    for (int k = 0; k < group; k++) seats[row][col + k] = nextId;
                    System.out.println("Booking successful. Booking ID: " + nextId++);
                }

            } else if (choice == 2) {
                int id = getNumber("Booking ID: ", 1, 1000000);
                boolean found = false;

                for (int[] row : seats)
                    for (int c = 0; c < row.length; c++)
                        if (row[c] == id) {
                            row[c] = 0;
                            found = true;
                        }

                System.out.println(found ? "Booking cancelled." : "Booking ID not found.");

            } else if (choice == 3) {
                System.out.println("Seats (0 = Available, Number = Booking ID)");
                showSeats(seats);
                System.out.println("Available seats: " + countAvailable(seats));
            }
        } while (choice != 0);
    }

    // 10. WEEKLY INVENTORY AND LOST SALES
    static void weeklyInventory() {
        String[] names = {"Product 1", "Product 2", "Product 3"};
        int[] stock = {10, 15, 20}, reorder = {5, 5, 5}, price = {100, 50, 25};
        int[] lost = new int[3], soldTotal = new int[3], revenue = new int[3];
        int[] dailyRevenue = new int[7];

        int opening = stock[0] + stock[1] + stock[2];
        int deliveries = 0, sales = 0;

        for (int day = 0; day < 7; day++) {
            System.out.println("\nDAY " + (day + 1));

            for (int p = 0; p < 3; p++) {
                int delivery = getNumber(names[p] + " delivery: ", 0, 1000);
                int demand = getNumber(names[p] + " demand: ", 0, 1000);
                int available = stock[p] + delivery;
                int sold = Math.min(demand, available);

                deliveries += delivery;
                lost[p] += demand - sold;
                soldTotal[p] += sold;
                revenue[p] += sold * price[p];
                dailyRevenue[day] += sold * price[p];
                stock[p] = available - sold;
                sales += sold;
            }
        }

        for (int p = 0; p < 3; p++) {
            System.out.println("\n" + names[p]);
            System.out.println("Units sold: " + soldTotal[p]);
            System.out.println("Lost units: " + lost[p]);
            System.out.println("Revenue: PHP " + revenue[p]);
            System.out.println("Final stock: " + stock[p]);
            if (stock[p] <= reorder[p]) System.out.println("LOW STOCK ALERT");
        }

        int highest = dailyRevenue[0];
        for (int day = 1; day < 7; day++)
            highest = Math.max(highest, dailyRevenue[day]);

        System.out.println("\nDaily revenue:");
        for (int day = 0; day < 7; day++)
            System.out.println("Day " + (day + 1) + ": PHP " + dailyRevenue[day]);

        System.out.println("Highest daily revenue: PHP " + highest);
        System.out.print("Day(s): ");
        for (int day = 0; day < 7; day++)
            if (dailyRevenue[day] == highest) System.out.print((day + 1) + " ");

        int closing = stock[0] + stock[1] + stock[2];
        System.out.println("\nStock check: Opening stock + deliveries - sales = closing stock");
        System.out.println(opening + " + " + deliveries + " - " + sales + " = " + closing);
    }
}

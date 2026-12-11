package Esame;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RepairShop shop =
                new RepairShop();

        shop.addHardwareRepair(
                "Marco",
                "Lenovo ThinkPad T14",
                7,
                2.5,
                "Battery",
                89.90,
                false);

        shop.addHardwareRepair(
                "Giulia",
                "iPhone 13",
                9,
                1.0,
                "Screen",
                179.00,
                true);

        shop.addSoftwareRepair(
                "Andrea",
                "HP Pavilion 15",
                3,
                3.0,
                "Windows 11",
                true,
                60.0);

        shop.addSoftwareRepair(
                "Sara",
                "MacBook Air M1",
                5,
                1.5,
                "macOS",
                false,
                0.0);

        int choice;

        do {

            System.out.println("\n=== TECH REPAIR SHOP ===");
            System.out.println("1. Show pending tickets");
            System.out.println("2. Show completed tickets");
            System.out.println("3. Add hardware repair");
            System.out.println("4. Add software repair");
            System.out.println("5. Search by priority");
            System.out.println("6. Show completed repair cost");
            System.out.println("7. Complete repair");
            System.out.println("8. Show revenue");
            System.out.println("9. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    shop.printPending();
                    break;

                case 2:

                    shop.printCompleted();
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Customer: ");
                    String cust = sc.nextLine();

                    System.out.print("Device: ");
                    String dev = sc.nextLine();

                    System.out.print("Priority: ");
                    int pr = sc.nextInt();

                    System.out.print("Hours: ");
                    double h = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Part: ");
                    String part = sc.nextLine();

                    System.out.print("Part cost: ");
                    double cost = sc.nextDouble();

                    System.out.print("Warranty (true/false): ");
                    boolean w = sc.nextBoolean();

                    shop.addHardwareRepair(
                            cust, dev, pr, h,
                            part, cost, w);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Customer: ");
                    String c = sc.nextLine();

                    System.out.print("Device: ");
                    String d = sc.nextLine();

                    System.out.print("Priority: ");
                    int p = sc.nextInt();

                    System.out.print("Hours: ");
                    double hrs = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("OS: ");
                    String os = sc.nextLine();

                    System.out.print("Data recovery (true/false): ");
                    boolean rec = sc.nextBoolean();

                    System.out.print("Recovery fee: ");
                    double fee = sc.nextDouble();

                    shop.addSoftwareRepair(
                            c, d, p, hrs,
                            os, rec, fee);

                    break;

                case 5:

                    System.out.print("Min priority: ");
                    int p1 = sc.nextInt();

                    System.out.print("Max priority: ");
                    int p2 = sc.nextInt();

                    ArrayList<RepairTicket> list =
                            shop.getAllWithinPriority(
                                    p1, p2);

                    for (RepairTicket r : list)
                        System.out.println(r);

                    break;

                case 6:

                    System.out.print("Ticket ID: ");
                    int id = sc.nextInt();

                    System.out.println(
                            "Cost = €" +
                            shop.getCost(id));

                    break;

                case 7:

                    System.out.print("Ticket ID: ");
                    int ticketId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print("Technician: ");
                    String tech =
                            sc.nextLine();

                    System.out.print("Hourly rate: ");
                    double rate =
                            sc.nextDouble();

                    if (shop.completeRepair(
                            ticketId,
                            tech,
                            rate)) {

                        System.out.println(
                                "Charged €" +
                                shop.getCost(
                                        ticketId));
                    }
                    else {

                        System.out.println(
                                "Ticket not found.");
                    }

                    break;

                case 8:

                    System.out.println(
                            "Revenue = €" +
                            shop.getRevenue());

                    break;

                case 9:

                    System.out.println(
                            "Program terminated.");

                    break;

                default:

                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 9);

        sc.close();
    }
}
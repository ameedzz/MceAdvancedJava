package edu.mce.mon.MobileStore;

import edu.mce.mon.MobileStore.services.StreamServices;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        StreamServices service = new StreamServices();
        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== MOBILE MENU ====");
            System.out.println("1. Show All Mobiles");
            System.out.println("2. Filter by Brand & Price");
            System.out.println("3. Find Mobile (Brand & Model)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scan.nextInt();
            scan.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    service.showAllMobiles();
                    break;

                case 2:
                    service.filterMobilesByBrandAndPrice();
                    break;

                case 3:
                    service.findMobileByInput();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}

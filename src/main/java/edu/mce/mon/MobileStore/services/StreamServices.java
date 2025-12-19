package edu.mce.mon.MobileStore.services;

import edu.mce.mon.MobileStore.models.Mobile;
import edu.mce.mon.MobileStore.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class StreamServices {

    private MobileRepository repo = new MobileRepository();
    private Scanner scan = new Scanner(System.in);

    // Show all mobiles
    public void showAllMobiles() {
        repo.readMobiles().forEach(System.out::println);
    }

    // Filter by Brand & Price
    public void filterMobilesByBrandAndPrice() {

        System.out.print("Enter Brand: ");
        String brand = scan.nextLine();

        System.out.print("Enter Minimum Price: ");
        double price = scan.nextDouble();
        scan.nextLine();

        repo.readMobiles().stream()
                .filter(m -> m.getBrand().equalsIgnoreCase(brand))
                .filter(m -> m.getPrice() > price)
                .forEach(System.out::println);
    }

    // ✅ FIND MOBILE BY BRAND & MODEL (STARTS WITH)
    public void findMobile(String brand, String model) {

        List<Mobile> mobiles = repo.readMobiles();

        mobiles.stream()
                .filter(mobile -> mobile.getBrand().equalsIgnoreCase(brand))
                .filter(mobile -> mobile.getModel().startsWith(model))
                .forEach(System.out::println);
    }

    // Optional interactive version
    public void findMobileByInput() {

        System.out.print("Enter Brand: ");
        String brand = scan.nextLine();

        System.out.print("Enter Model (starts with): ");
        String model = scan.nextLine();

        findMobile(brand, model);
    }
}

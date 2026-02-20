package com.market;

import com.market.service.ProductService;
import com.market.service.UserService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        ProductService productService = new ProductService();

        int choice;

        do {
            System.out.println("\n=== SIMPLE MARKET APP ===");
            System.out.println("1. Add User");
            System.out.println("2. Add Product");
            System.out.println("3. Show Users");
            System.out.println("4. Show Products");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    userService.createUser(name, email);
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String productName = scanner.nextLine();
                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    productService.createProduct(productName, price);
                    break;

                case 3:
                    userService.showAllUsers();
                    break;

                case 4:
                    productService.showAllProducts();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }
}
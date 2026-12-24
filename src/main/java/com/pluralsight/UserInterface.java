package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private DataManager dataManager;

    public UserInterface( DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void display() {
        while (true) {
            System.out.println("What do you want to do?");
            System.out.println("  1) Display all products");
            System.out.println("  2) Display all customers");
            System.out.println("  3) Display all categories");
            System.out.println("  0) Exit");
            System.out.print("Select your choice: ");

            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            } else if (choice == 1) {
                dataManager.displayProducts();
            } else if (choice == 2) {
                dataManager.displayCustomers();
            } else if (choice == 3) {
                dataManager.displayCategories();
                System.out.print("Enter a category ID: ");
                int categoryChoice = scanner.nextInt();
                dataManager.displayProductsByCategory(categoryChoice);
            }

        }
    }

}

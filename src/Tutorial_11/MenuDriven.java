package Tutorial_11;

import java.util.Scanner;

public class MenuDriven {
    public static void addItem(){
        System.out.println("Adding a new item...");
    }
    public static void itemList(){
        System.out.println("Listing all items...");
    }
    public static void editItem(){
        System.out.println("Editing an item...");
    }
    public static void removeItem(){
        System.out.println("Removing an item...");
    }
    public static void quit(){
        System.out.println("Goodbye!");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        while(n!=5) {
            System.out.println("[1] Add item");
            System.out.println("[2] Item list");
            System.out.println("[3] Edit an item");
            System.out.println("[4] Remove an item");
            System.out.println("[5] Quit");
            System.out.print("Choose an option: ");
            n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    addItem();
                    break;
                case 2:
                    itemList();
                    break;
                case 3:
                    editItem();
                    break;
                case 4:
                    removeItem();
                    break;
                case 5:
                    quit();
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
        sc.close();
    }
}

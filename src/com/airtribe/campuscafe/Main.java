package com.airtribe.campuscafe;

import java.util.Scanner;

public class Main {
    
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    if (count == 10) {
                        System.out.println("Cannot add more products, inventory is full.");
                    } else if (price <= 0 || quantity < 0) {
                        System.out.println("Error: Price must be greater than 0 and quantity cannot be negative.");
                    } else {
                        products[count] = new Product(name, price, quantity);
                        count++;
                        System.out.println("Product added successfully.");
                    }
                    sc.nextLine();
                    break;
                case 2:
                    if(count==0){
                        System.out.println("No products to display.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.print((i + 1) + ". ");
                            products[i].display();
                        }
                    }
                    break;
                case 3:
                    if(count==0){
                        System.out.println("No products to display.");
                    } else {
                        double totalStockValue = 0;
                        for (int i = 0; i < count; i++) {
                            totalStockValue += products[i].stockValue();
                        }
                        System.out.println("Total stock value: Rs " + totalStockValue);
                    }
                    break;
                case 4:
                    if(count==0){
                        System.out.println("No products to display.");
                    } else {
                        double totalPrice = 0;
                        for (int i = 0; i < count; i++) {
                            totalPrice += products[i].price;
                        }
                        double averagePrice = totalPrice / count;
                        System.out.println("Average price: Rs " + averagePrice);
                        System.out.println("Average price (rounded down): Rs " + (int)averagePrice);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();

                    if(num<1 || num >count){
                        System.out.println("Error: Invalid product number.");
                    }
                    else if(extra <= 0){
                        System.out.println("Error: Quantity to add must be greater than 0.");
                    }
                    else if(count==0){
                        System.out.println("No products to display.");
                    }
                    else{
                        products[num - 1].quantity += extra;
                        System.out.println("Product restocked successfully.");
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if(n<1 || n >count){
                        System.out.println("Error: Invalid product number.");
                    }
                    else if(count==0){
                        System.out.println("No products to display.");
                    }
                    else if(count == 10){
                        System.out.println("Cannot duplicate product, inventory is full.");
                    }
                    else{
                        products[count] = new Product(products[n - 1]);
                        count++;
                        System.out.println("Product duplicated successfully.");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }    

        // public static void main(String[] args) {
        //     Product p1 = new Product("Tea", 10.5, 5);
        //     Product p2 = new Product(p1); // using copy constructor

        //     p2.name = "Coffee"; // changing name of p2
        //     p1.display();
        //     p2.display();
        //     System.out.println("Total products: " + Product.totalProducts); 
        // }

}

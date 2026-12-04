package application;

import entities.Product;

import java.util.Scanner;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Product product = new Product();

        System.out.printf("Enter product data:");
        System.out.println();
        System.out.println("Name:");
        product.name = sc.nextLine();
        System.out.println("Price:");
        product.price = sc.nextDouble();
        System.out.println("Quantity in stock:");
        product.quantity = sc.nextInt();
    }
}

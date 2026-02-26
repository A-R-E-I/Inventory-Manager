package javaPack;

import java.util.Scanner;

public class ManagerMain {

	public static void main(String[] args) {

			//Direction for the user

			System.out.println("Directions: Please enter the name, price, and quantity for 5 products and the program will calculate the total price.\n\n");

			Scanner input = new Scanner(System.in);

			//Array that will store 5 product info

			InventoryInfo[] products = new InventoryInfo[5];

			//Loops 5 times to collect info for each product

			for (int i = 0; i < 5; i++) {

			System.out.println("Enter details for product " + (i + 1));

			//Product name

			System.out.print("Name: ");

			String name = input.nextLine();

			//Product price

			System.out.print("Price: ");

			double price = input.nextDouble();

			//Product amount

			System.out.print("Quantity: ");

			int quantity = input.nextInt();

			input.nextLine();

			//Stores all info in the array

			products[i] = new InventoryInfo(name, price, quantity);

			System.out.println();

			}

			//Stores the total value of all products

			double totalvalue = 0;

			for (int i = 0; i < 5; i++) {

			totalvalue += products[i].Totalvalue();

			}

			//Displays the total inventory value

			System.out.println("Total Inventory Value: $" + totalvalue);

			input.close();

	}

}

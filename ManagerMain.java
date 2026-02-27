package javaPack;

import java.util.Scanner;

public class ManagerMain {
	
	public static void main(String[] args) 
		{
			Scanner input = new Scanner(System.in);
			
			System.out.print("Enter the number of products: ");
			int prodnum = input.nextInt();
			input.nextLine();
			
			InventoryInfo[] products = new InventoryInfo[prodnum];
			
			for (int i = 0; i < prodnum; i++) 
			{
				System.out.println("Enter product " + (i + 1) + " info");
				System.out.print("Name: ");
				String name = input.nextLine();

				System.out.print("Price: ");
				double price = input.nextDouble();
				
				System.out.print("Quantity: ");
				int quantity = input.nextInt();
			
				input.nextLine();
				
				products[i] = new InventoryInfo(name, price, quantity);

				System.out.println();
			}

			double Finalprice = 0;
			for (int i = 0; i < prodnum; i++) 
			{
				Finalprice += products[i].Totalvalue();
			}
			
			System.out.println("Total Price: $" + Finalprice);
			
		}
}
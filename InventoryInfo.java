package javaPack;

public class InventoryInfo {
	//Stores the product's info

	private String name; //Name of the product

	private double price; //Price of the product

	private int quantity; //Quantity of the product

	//Assigns parameter value to these variables

	public InventoryInfo(String name, double price, int quantity) {

	this.name = name;

	this.price = price;

	this.quantity = quantity;

	}

	//Returns the name of the product

	public String Name() {

	return name;

	}

	//Returns the price of the product

	public double Price() {

	return price;

	}

	//Returns the quantity of the product

	public int Quantity() {

	return quantity;

	}

	//Calculates the total value of the products

	public double Totalvalue() {

	return price * quantity;

	}

}

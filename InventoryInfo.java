package javaPack;

public class InventoryInfo {

	private String name; 
	private double price; 
	private int quantity; 

	public InventoryInfo(String name, double price, int quantity) 
	{
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public String Name() 
	{
		return name;
	}
	
	public double Price() 
	{
		return price;
	}
	
	public int Quantity() 
	{
		return quantity;
	}
	
	public double Totalvalue() 
	{
		return price * quantity;
	}

}
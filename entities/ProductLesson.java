package entities;

public class ProductLesson {
	//public String name;
	//public double price;
	//public int quantity;
	
	// main constructor
	/*public ProductLesson(String name, double price, int quantity) {
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}*/
	
	/*public ProductLesson(String name, double price) {
		this.name = name;
		this.price = price;
		this.quantity = 0;
	}*/
	
	private String name;
	private double price;
	private int quantity;
	
	public ProductLesson() {}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public double getPrice() {
		return this.price;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getQuantity() {
		return this.quantity;
	}
	
	public void addProducts(int quantity) {
		this.quantity += quantity;
	}
	
	public void removeProducts(int quantity) {
		this.quantity -= quantity;
	}

	@Override
	public String toString() {
		return "ProductLesson [name=" + this.getName() 
				+ ", price=" + this.getPrice() 
				+ ", quantity=" + this.getQuantity() 
				+ "]"
		;
	}
	
	
}

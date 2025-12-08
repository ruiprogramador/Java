package entities.exercises.orders;

public class OrderItem {
	private Integer quantity;
	//private Double price;
	private Product prod;
	
	public OrderItem(Integer quantity, /*Double price,*/ Product p) {
		this.quantity = quantity;
		//this.price = price;
		this.prod = p;
		
	}
	public Product getProd() {
		return prod;
	}
	public void setProd(Product prod) {
		this.prod = prod;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	/*public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}*/
	public double subTotal() {
		return this.quantity * this.getProd().getPrice();
	}
}

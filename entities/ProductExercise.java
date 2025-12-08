package entities;

public class ProductExercise {
	public String product_name;
	public double price_product;
	public double qty_product;
	
	public double totalValueInStock() {
		return this.qty_product * this.price_product;
	}
	
	public double addProducts(int quantity) {
		this.qty_product += quantity;
		return this.qty_product;
	}
	
	public double removeProducts(int quantity) {
		this.qty_product -= quantity;
		return this.qty_product;
	}
	
	public void showData() {
		System.out.printf(
				"Product data: %s, $ %.2f price_product, %.0f units, Total: $ %.2f\n"
				, this.product_name
				, this.price_product
				, this.qty_product 
				//, (this.qty_product) * this.price_product
				, this.totalValueInStock()
		);
	}
	
	public void updatedData() {
		System.out.printf(
				"Updated data: %s, $ %.2f price_product, %.0f units, Total: $ %.2f\n"
				, this.product_name
				, this.price_product
				, this.qty_product 
				//, (this.qty_product) * this.price_product
				, this.totalValueInStock()
		);
	}
	
	public String toString() {
		return 
				this.product_name 
				+ ", $ " 
				+ String.format("%.2f", this.price_product)
				+ ", "
				+ this.qty_product 
				+ " units, Total: $ "
				//, (this.qty_product) * this.price_product
				+ String.format("%.2f", this.totalValueInStock())
		);
	}
}

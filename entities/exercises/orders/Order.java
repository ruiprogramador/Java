package entities.exercises.orders;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
	private LocalDateTime moment = LocalDateTime.now();
	private OrderStatus order_status;
	private Client client;
	private List<OrderItem> order_items = new ArrayList<OrderItem>();
	
	private static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy.MM.dd hh:mm:ss");
	
	public Order(/*LocalDateTime moment, */OrderStatus order_status, Client c) {
		//this.moment = moment;
		this.order_status = order_status;
		this.client = c;
	}

	public String getMoment() {
		// return this.moment;
		return this.moment.format(dtf);
	}

	public void setMoment(LocalDateTime moment) {
		this.moment = moment;
	}

	public OrderStatus getOrder_status() {
		return order_status;
	}

	public void setOrder_status(OrderStatus order_status) {
		this.order_status = order_status;
	}
	
	public void addItem(OrderItem item) {
		this.order_items.add(item);
	}
	
	public void removeItem(OrderItem item) {
		this.order_items.remove(item);
	}
	
	public double total() {
		return this.order_items
				.stream()
				.mapToDouble(OrderItem::subTotal)
				.sum()
		;
	}

	@Override
	public String toString() {
		/*String message = 
				"Order moment: "+ this.moment 
				+ "\n Order Status:" + this.order_status
				+ "\n Client:" + this.client.getName() + " (" + this.client.getBirthDate() + ") - " + this.client.getEmail() 
				+ "\n Order items:"
		;
		this.order_items.forEach(
			n -> message += "\n" + n.getProd().getName() + "Quantity:" + n.getQuantity() + ", Subtotal: $" + String.format("%.2f", Math.round(n.subTotal()))
		)
		message += "\n Total: $" + this.total();
		return message;*/
		
		StringBuilder message = new StringBuilder();
		message.append("Order moment: "+ this.getMoment());
		message.append("\nOrder Status: " + this.getOrder_status().name());
		message.append("\nClient:" + this.client.getName() + " (" + this.client.getBirthDate() + ") - " + this.client.getEmail());
		/*this.order_items.forEach(
				n -> message.append("\n" + n.getProd().getName()) 
					.append("Quantity:" + n.getQuantity())
					.append(", Subtotal: $")
					.append(String.format("%.2f", n.subTotal()))
		);*/
		message.append("Order items: ");
		for(OrderItem ord : this.order_items) {
			message.append("\n" + ord.getProd().getName()) 
			.append(", Quantity: " + ord.getQuantity())
			.append(", Subtotal: $")
			.append(String.format("%.2f", ord.subTotal()));
		}
		message.append("\nTotal: $" + String.format("%.2f", this.total()));
		
		return message.toString();
	}
}

package entities.practising;

import java.util.Date;

import entities.OrderStatus;

public class Orders {
	private Integer id;
	private Date moment;
	private OrderStatus order_status;
	
	public Orders(Integer id, Date moment, OrderStatus order_status) {
		this.id = id;
		this.moment = moment;
		this.order_status = order_status;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Date getMoment() {
		return moment;
	}
	public void setMoment(Date moment) {
		this.moment = moment;
	}
	public OrderStatus getOrder_status() {
		return order_status;
	}
	public void setOrder_status(OrderStatus order_status) {
		this.order_status = order_status;
	}
	
	public String toString() {
		return "ID : " + this.id + "\nDate : " + this.moment + "\nOrder Status : " + this.order_status;
	}
}

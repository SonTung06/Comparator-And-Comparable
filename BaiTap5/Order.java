package BaiTap5;

import java.util.*;

public class Order {
	private String orderId;
	private String customerName;
	private ArrayList<OrderItem> listItems = new ArrayList<>();

	public Order(String orderId, String customerName) {
		this.orderId = orderId;
		this.customerName = customerName;
	}

	public void addItem(OrderItem item) {
		listItems.add(item);
	}

	public double getTotal() {
		double sum = 0;
		for (OrderItem i : listItems) {
			sum += i.getTotal();
		}
		return sum;
	}

	public String getOrderId() {
		return orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String toString() {
		return orderId + " | " + customerName + " | Total: " + getTotal();
	}

	public void showDetail() {
		System.out.println(this);
		for (OrderItem i : listItems) {
			System.out.println("   " + i);
		}
	}

}

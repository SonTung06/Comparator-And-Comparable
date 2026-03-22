package BaiTap2;

import java.util.*;

public class Product implements Comparable<Product> {
	private String id;
	private String name;
	private double price;
	private int quantity;

	public Product(String id, String name, double price, int quantity) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return id + " - " + name + " - " + price + " - " + quantity;
	}

	@Override
	public int compareTo(Product o) {
		return Double.compare(this.price, o.price);
	}
}

package BaiTap5;

public class Product implements Comparable<Product> {
	private String id;
	private String name;
	private double price;

	public Product(String id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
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

	@Override
	public int compareTo(Product o) {
		return Double.compare(this.price, o.price);
	}

	public String toString() {
		return id + " | " + name + " | " + price;
	}

}

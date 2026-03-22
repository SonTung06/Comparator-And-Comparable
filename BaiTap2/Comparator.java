package BaiTap2;

import java.util.*;
import java.util.Comparator;

class SortByName implements Comparator<Product> {
	public int compare(Product a, Product b) {
		return a.getName().compareTo(b.getName());
	}
}

class SortByPriceDESC implements Comparator<Product> {
	public int compare(Product a, Product b) {
		return Double.compare(b.getPrice(), a.getPrice());
	}
}

class SortByQuantity implements Comparator<Product> {
	public int compare(Product a, Product b) {
		return Integer.compare(a.getQuantity(), b.getQuantity());
	}
}

class SortByPriceThenName implements Comparator<Product> {
	public int compare(Product a, Product b) {
		int cmp = Double.compare(a.getPrice(), b.getPrice());
		if (cmp == 0) {
			return a.getName().compareTo(b.getName());
		}
		return cmp;
	}
}

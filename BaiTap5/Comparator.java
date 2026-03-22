package BaiTap5;
import java.util.*;
class SortOrderByTotalASC implements Comparator<Order> {
	public int compare(Order a, Order b) {
		return Double.compare(a.getTotal(), b.getTotal());
	}
}

class SortOrderByTotalDESC implements Comparator<Order> {
	public int compare(Order a, Order b) {
		return Double.compare(b.getTotal(), a.getTotal());
	}
}

class SortOrderByCustomer implements Comparator<Order> {
	public int compare(Order a, Order b) {
		return a.getCustomerName().compareTo(b.getCustomerName());
	}
}

class SortOrderByCustomerThenTotal implements Comparator<Order> {
	public int compare(Order a, Order b) {
		int cmp = a.getCustomerName().compareTo(b.getCustomerName());
		if (cmp != 0)
			return cmp;
		return Double.compare(b.getTotal(), a.getTotal());
	}
}
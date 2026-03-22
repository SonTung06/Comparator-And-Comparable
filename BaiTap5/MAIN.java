package BaiTap5;

import java.util.*;

public class MAIN {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ArrayList<Product> products = new ArrayList<>();
		ArrayList<Order> orders = new ArrayList<>();
		HashMap<String, Product> mapProduct = new HashMap<>();

		int choice;

		do {
			System.out.println("===== MENU =====");
			System.out.println("1. Nhập sản phẩm");
			System.out.println("2. Hiển thị sản phẩm");
			System.out.println("3. Tạo đơn hàng");
			System.out.println("4. Hiển thị đơn hàng");
			System.out.println("5. Sort tổng tiền tăng");
			System.out.println("6. Sort tổng tiền giảm");
			System.out.println("7. Sort theo tên khách");
			System.out.println("8. Sort tên + tổng tiền");
			System.out.println("9. Tìm theo tên khách");
			System.out.println("10. Xóa theo orderId");
			System.out.println("11. Tổng doanh thu");
			System.out.println("0. Thoát");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				System.out.print("Số sản phẩm: ");
				int n = Integer.parseInt(sc.nextLine());
				for (int i = 0; i < n; i++) {
					System.out.print("ID: ");
					String id = sc.nextLine();
					System.out.print("Name: ");
					String name = sc.nextLine();
					System.out.print("Price: ");
					double price = Double.parseDouble(sc.nextLine());

					Product p = new Product(id, name, price);
					products.add(p);
					mapProduct.put(id, p);
				}
				break;

			case 2:
				products.forEach(System.out::println);
				break;

			case 3:
				System.out.print("Order ID: ");
				String oid = sc.nextLine();
				System.out.print("Customer Name: ");
				String cname = sc.nextLine();

				Order order = new Order(oid, cname);

				while (true) {
					System.out.print("Nhập product ID (0 để dừng): ");
					String pid = sc.nextLine();
					if (pid.equals("0"))
						break;

					Product p = mapProduct.get(pid);
					if (p == null) {
						System.out.println("Không tồn tại!");
						continue;
					}

					System.out.print("Quantity: ");
					int qty = Integer.parseInt(sc.nextLine());

					order.addItem(new OrderItem(p, qty));
				}

				orders.add(order);
				break;

			case 4:
				for (Order o : orders) {
					o.showDetail();
				}
				break;

			case 5:
				Collections.sort(orders, new SortOrderByTotalASC());
				break;

			case 6:
				Collections.sort(orders, new SortOrderByTotalDESC());
				break;

			case 7:
				Collections.sort(orders, new SortOrderByCustomer());
				break;

			case 8:
				Collections.sort(orders, new SortOrderByCustomerThenTotal());
				break;

			case 9:
				System.out.print("Nhập tên khách: ");
				String find = sc.nextLine();
				for (Order o : orders) {
					if (o.getCustomerName().equalsIgnoreCase(find)) {
						o.showDetail();
					}
				}
				break;

			case 10:
				System.out.print("Nhập orderId cần xóa: ");
				String rid = sc.nextLine();
				Iterator<Order> it = orders.iterator();
				while (it.hasNext()) {
					if (it.next().getOrderId().equals(rid)) {
						it.remove();
					}
				}
				break;

			case 11:
				double total = 0;
				for (Order o : orders) {
					total += o.getTotal();
				}
				System.out.println("Tổng doanh thu: " + total);
				break;

			case 0:
				System.out.println("Thoát...");
				break;
			}

		} while (choice != 0);
	}

}

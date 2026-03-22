package BaiTap2;

import java.util.*;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Product> list = new ArrayList<>();
		int choice = 0;

		do {
			System.out.println("===== MENU =====");
			System.out.println("1. Nhập danh sách sản phẩm");
			System.out.println("2. Hiển thị danh sách");
			System.out.println("3. Sắp xếp theo giá tăng");
			System.out.println("4. Sắp xếp theo tên");
			System.out.println("5. Sắp xếp theo giá giảm");
			System.out.println("6. Sắp xếp theo số lượng");
			System.out.println("7. Sắp xếp theo giá rồi tên");
			System.out.println("8. Tìm theo tên");
			System.out.println("9. Xóa theo id");
			System.out.println("0. Thoát");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				System.out.print("Nhập số sản phẩm: ");
				int n = Integer.parseInt(sc.nextLine());

				for (int i = 0; i < n; i++) {
					System.out.println("Nhập sản phẩm thứ " + (i + 1));

					System.out.print("ID: ");
					String id = sc.nextLine();

					System.out.print("Name: ");
					String name = sc.nextLine();

					System.out.print("Price: ");
					double price = sc.nextDouble();

					System.out.print("Quantity: ");
					int quantity = Integer.parseInt(sc.nextLine());

					list.add(new Product(id, name, price, quantity));
				}
				break;

			case 2:
				for (Product print : list) {
					System.out.println(print);
				}
				break;

			case 3:
				Collections.sort(list);
				break;

			case 4:
				Collections.sort(list, new SortByName());
				break;

			case 5:
				Collections.sort(list, new SortByPriceDESC());
				break;

			case 6:
				Collections.sort(list, new SortByQuantity());
				break;

			case 7:
				Collections.sort(list, new SortByPriceThenName());
				break;

			case 8:
				System.out.print("Nhập tên cần tìm: ");
				String findName = sc.nextLine();
				for (Product print : list) {
					if (print.getName().toLowerCase().contains(findName.toLowerCase())) {
						System.out.println(print);
					}
				}
				break;

			case 9:
				System.out.println("Nhập Id cần xóa: ");
				String removeId = sc.nextLine();
				Iterator<Product> it = list.iterator();
				while (it.hasNext()) {
				    Product p = it.next();
				    if (p.getId().equals(removeId)) {
				        it.remove();
				    }
				}
				break;

			case 0:
				System.out.println("Thoát");
				break;

			default:
				System.out.println("Chọn không hợp lệ");
			}

		} while (choice != 0);
	}
}

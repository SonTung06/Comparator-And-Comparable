package BaiTap3;

import java.util.*;

public class TEST {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Employee> list = new ArrayList<>();
		int choice;

		do {
			System.out.println("1. Nhập");
			System.out.println("2. Hiển thị");
			System.out.println("3. Sort lương tăng");
			System.out.println("4. Sort tên");
			System.out.println("5. Sort lương giảm");
			System.out.println("6. Sort tuổi");
			System.out.println("7. Sort tuổi + lương");
			System.out.println("8. Tìm theo tên");
			System.out.println("9. Xóa theo id");
			System.out.println("0. Thoát");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				System.out.print("Số lượng: ");
				int n = Integer.parseInt(sc.nextLine());
				for (int i = 0; i < n; i++) {
					System.out.print("ID: ");
					String id = sc.nextLine();
					System.out.print("Name: ");
					String name = sc.nextLine();
					System.out.print("Salary: ");
					double salary = Double.parseDouble(sc.nextLine());
					System.out.print("Age: ");
					int age = Integer.parseInt(sc.nextLine());

					list.add(new Employee(id, name, salary, age));
				}
				break;

			case 2:
				System.out.println("Hiển thị danh sách: ");
				for (Employee print : list) {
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
				Collections.sort(list, new SortBySalaryDESC());
				break;

			case 6:
				Collections.sort(list, new SortByAge());
				break;

			case 7:
				Collections.sort(list, new SortByAgeThenSalary());
				break;

			case 8:
				System.out.print("Nhập tên: ");
				String nameSearch = sc.nextLine();
				for (Employee e : list) {
					if (e.getName().equalsIgnoreCase(nameSearch)) {
						System.out.println(e);
					}
				}
				break;

			case 9:
				System.out.print("Nhập ID cần xóa: ");
				String removeId = sc.nextLine();
				Iterator<Employee> it = list.iterator();
				while (it.hasNext()) {
					if (it.next().getId().equals(removeId)) {
						it.remove();
					}
				}
				break;

			case 0:
				System.out.println("Thoát chương trình...");
				break;

			default:
				System.out.println("Nhập sai!");
			}

		} while (choice != 0);
	}

}

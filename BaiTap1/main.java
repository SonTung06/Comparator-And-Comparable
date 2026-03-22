package BaiTap1;

import java.util.*;

public class main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student1> list = new ArrayList<>();
		int choice = 0;
		do {
			System.out.println("===== MENU =====");
			System.out.println("1. Nhập danh sách");
			System.out.println("2. Hiển thị");
			System.out.println("3. Sắp xếp theo ID");
			System.out.println("4. Sắp xếp theo Name");
			System.out.println("5. Sắp xếp GPA tăng");
			System.out.println("6. Sắp xếp GPA giảm");
			System.out.println("7. Name tăng, nếu trùng GPA giảm");
			System.out.println("8. Tìm theo tên");
			System.out.println("9. Xóa theo ID");
			System.out.println("0. Thoát");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				System.out.println("Nhập vào số lượng: ");
				int n = sc.nextInt();
				sc.nextLine();
				for (int i = 0; i < n; i++) {
					System.out.println("Nhân viên thứ " + (i + 1));
					System.out.println("Nhập vào id: ");
					String id = sc.nextLine();
					System.out.println("Nhập vào tên: ");
					String name = sc.nextLine();
					System.out.println("Nhập vào gpa: ");
					double gpa = Double.parseDouble(sc.nextLine());
					list.add(new Student1(id, name, gpa));
				}
				break;
			case 2:
				System.out.println("Hiển thị danh sách: ");
				for (Student1 print : list) {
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
				Collections.sort(list, new SortByGpaASC());
				break;
			case 6:
				Collections.sort(list, new SortByGpaDESC());
				break;
			case 7:
				Collections.sort(list, new SortByNameThenGpa());
				break;
			case 8:
				System.out.println("Nhập tên cần tìm:");
				String name = sc.nextLine().toLowerCase();
				for (Student1 print : list) {
					if (print.getName().contains(name)) {
						System.out.println(print);
					}
				}
				break;
			case 9:
				System.out.print("Nhập ID cần xóa: ");
				String idDelete = sc.nextLine();

				Iterator<Student1> it = list.iterator();
				while (it.hasNext()) {
					if (it.next().getId().equalsIgnoreCase(idDelete)) {
						it.remove();
					}
				}
				break;
			default:
				System.out.println("Lựa chọn không hợp lệ, lựa chọn lại");
				break;
			}
		} while (choice != 0);

	}
}

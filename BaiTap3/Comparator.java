package BaiTap3;

import java.util.*;

class SortByName implements Comparator<Employee> {
	public int compare(Employee a, Employee b) {
		return a.getName().compareTo(b.getName());
	}
}

class SortBySalaryDESC implements Comparator<Employee> {
	public int compare(Employee a, Employee b) {
		return Double.compare(b.getSalary(), a.getSalary());
	}
}

class SortByAge implements Comparator<Employee> {
	public int compare(Employee a, Employee b) {
		return Integer.compare(a.getAge(), b.getAge());
	}
}

class SortByAgeThenSalary implements Comparator<Employee> {
	public int compare(Employee a, Employee b) {
		if (a.getAge() != b.getAge()) {
			return Integer.compare(a.getAge(), b.getAge());
		}
		return Double.compare(b.getSalary(), a.getSalary());
	}
}
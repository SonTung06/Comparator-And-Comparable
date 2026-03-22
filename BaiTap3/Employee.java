package BaiTap3;

import java.util.*;

public class Employee implements Comparable<Employee> {
	private String id;
	private String name;
	private double salary;
	private int age;

	public Employee(String id, String name, double salary, int age) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.age = age;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public int getAge() {
		return age;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public int compareTo(Employee o) {
		return Double.compare(this.salary, o.salary);
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + salary + " | " + age;
	}

}

package BaiTap1;

import java.util.*;

public class Student1 implements Comparable<Student1> {
	private String id;
	private String name;
	private double gpa;

	public Student1(String id, String name, double gpa) {
		this.id = id;
		this.name = name;
		this.gpa = gpa;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", gpa=" + gpa + "]";
	}

	@Override
	public int compareTo(Student1 o) {
		return this.id.compareTo(o.id);
	}

}

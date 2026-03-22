package BaiTap1;

import java.util.*;

class SortByName implements Comparator<Student1> {
	@Override
	public int compare(Student1 o1, Student1 o2) {
		return o1.getName().compareTo(o2.getName());
	}
}

class SortByGpaASC implements Comparator<Student1> {
	public int compare(Student1 o1, Student1 o2) {
		return Double.compare(o1.getGpa(), o2.getGpa());
	}
}

class SortByGpaDESC implements Comparator<Student1> {
	public int compare(Student1 s1, Student1 s2) {
		return Double.compare(s2.getGpa(), s1.getGpa());
	}
}

class SortByNameThenGpa implements Comparator<Student1> {
	public int compare(Student1 s1, Student1 s2) {
		int nameCompare = s1.getName().compareToIgnoreCase(s2.getName());
		if (nameCompare != 0) {
			return nameCompare;
		}
		return Double.compare(s2.getGpa(), s1.getGpa());
	}
}

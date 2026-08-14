package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {

	static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("*********Student Management System**********");
		System.out.println("*************Welcome********************");

		Student s1 = new Student("Kajal", 22, "S-12");
		/*
		 * s1 here is reference variable has unique identification having memory in heap
		 * 1. when object is created class is loaded in heap memory 2. Instance variable
		 * will be created 3. constructor will be called
		 */
		studentList = new ArrayList<Student>();

		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("C#");

		s1.printStudentInfo();

		Student s2 = new Student("Uday", 21, "S-10");
		s2.enrollCourse("Java");

		Student s3 = new Student("Ritu", 24, "S-11");
		s3.enrollCourse("Devops");

		Student s4 = new Student("Ajinkya", 24, "S-15");
		s4.enrollCourse("Devops");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		// arraylist store the object in sequence
		Student result = findStudentById("S-13");
		System.out.println("Result!!" + result);

		sortByName();

	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

//		Comparator<Student> studentNameComparator = new Comparator<Student>() {
//
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//
//				return o1.getName().compareTo(o2.getName());
//			}
//		};

		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);

	}

	public static Student findStudentById(String studentId) {
		Student result = null;

		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data Found!!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}
		return result;
	}

}

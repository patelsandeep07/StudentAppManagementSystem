package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("*********Student Management System**********");
		System.out.println("*************Welcome********************");
		while (true) {
			System.out.println("*************Welcome********************");
			studentList = new ArrayList<Student>();
			scanner = new Scanner(System.in);

			System.out.println("Select an Option...");
			System.out.println("1. Register a Student");
			System.out.println("2. Find Student with StudentId");
			System.out.println("3. List all the student information");
			System.out.println("4. List Student information in sorted order");
			System.out.println("5. Exit");

			int option = scanner.nextInt();
			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid option selected!....Enter between 1 to 5");
			}
		}
	}

	private static void exit() {
		System.exit(0);

	}

	private static void printAllStudentData() {

		if (studentList.size() > 0) {
			System.out.println("----------------Print All Student Data!-----------------");
			for (Student student : studentList) {
				student.printStudentInfo();
			}
			System.out.println("---------------------------------");
		} else {
			System.err.println("---------------Student List is Empty-------------");
		}
	}

	private static void findStudentById(Scanner scanner2) {
		// TODO Auto-generated method stub

		System.out.println("---------------------Enter the StudentId---------------");
		String studentId = scanner2.next();
		Student studentFound = null;

		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No Data Found!!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}
		studentFound.printStudentInfo();

	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter Student Name...");
		String studentName = scanner2.next();

		System.out.println("Enter Student age...");
		int studentAge = scanner2.nextInt();

		System.out.println("Enter StudentId...");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);
		System.out.println("Enter the course to be enrolled!!..type Done to exit");
		while (true) {

			String courseName = scanner2.next();

			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();

		System.out.println("Student Added successfully!");

	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (studentName1, studentName2) -> studentName1.getName()
				.compareTo(studentName2.getName());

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

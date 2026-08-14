package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*********Student Management System**********");
		System.out.println("*************Welcome********************");

		Student s1 = new Student("Kajal", 22, "S-2344");
		/*
		 * s1 here is reference variable has unique identification having memory in heap
		 * 1. when object is created class is loaded in heap memory 2. Instance variable
		 * will be created 3. constructor will be called
		 */

		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("C#");
		// System.out.println(s1);

		s1.printStudentInfo();

		Student s2 = new Student("Uday", 21, "S-6543");
		s2.enrollCourse("Java");
		// System.out.println(s2);
		s2.printStudentInfo();

		Student s3 = new Student("Ritu", 24, "S-675");
		s3.enrollCourse("Devops");
		// System.out.println(s3);
		s3.printStudentInfo();

	}

}

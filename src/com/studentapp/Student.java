package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	/*
	 * variable created inside the class and are non static then those variable are
	 * called as instance variable instance variable always marked as private to
	 * protect it from illegal value assignment
	 */

	// variable inside the class which are static are class variable
	// String is non primitive data type its default value is null as variable is
	// reference variable
	// int is also primitive data type default value is 0
	// list is non primitive data type default value is null
	// attribute are always instance variable
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public Student(String name, int age, String studentId) {

		super(); // super is used to call parent constructor

		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-[0-9]+$"; // we can also put \\d instead of 0-9
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student Id...use the format S-1234");
			return false;
		}
	}

	public void enrollCourse(String course) {

		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " successfully");
			} else {
				System.err.println("Student is already enrolled to the course " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("===========Student Information===========");

		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student studentId: " + studentId);
		System.out.println("Enrollred for: " + courses);

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!!! Student age needs to be between 19 and 35.");
			return false;
		}
	}

	public boolean validateName(String name) {
		// kajal
		String nameRegex = "^[a-zA-Z\\s]+$";
		// ^ -> start of the string
		// a-zA-Z alphabet
		// \\s -> spac
		// + -> it can comes again
		// $ -> end
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name! Please enter alphabets only");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid Course Name!!! Please select Courses from the List!! [Java,DSA,DevOps]");
		}
		return false;
	}

}

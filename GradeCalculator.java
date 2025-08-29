package com.codegnan.ControlStatements;

import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the marks : ");
		int marks = scanner.nextInt();
		if(marks >= 90) {
			System.out.println("Grade is O");
		}else {
			if(marks >= 80) {
				System.out.println("Grade is S");
			}else {
				if(marks >= 70) {
					System.out.println("Grade is A");
				}else {
					if(marks >= 60) {
						System.out.println("Grade is B");
					}else {
						if(marks >= 50) {
							System.out.println("Grade is C");
						}else {
							if(marks >= 35) {
								System.out.println("Grade is D");
							}else {
								System.out.println("Grade is F");
							}
						}
					}
				}
			}
		}
	}
}
				

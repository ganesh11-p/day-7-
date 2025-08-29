package com.codegnan.ControlStatements;

import java.util.Scanner;

public class Wishes {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the city name : ");
		String city = scanner.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("Hello Hyderabadi... Adab...");
		}else {
			if(city.equalsIgnoreCase("kannada")) {
				System.out.println("Hello Kannadiga.. Namestara..");
			}else {
				if(city.equalsIgnoreCase("chennai")) {
					System.out.println("hello Madarsi.. Vanakam..");
				}else {
					if(city.equalsIgnoreCase("Rajahmundry")) {
						System.out.println("hello Rajahmundrainas.. Namaskaram..");
					}else {
					System.out.println("Enter Valid city name");
				}
			}
		}

	}
	}

}

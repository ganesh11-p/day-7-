package com.codegnan.ControlStatements;

import java.util.Scanner;

public class IfElseStatement {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double accountBalance = 50000.0;
		System.out.println("Enter withdraw amount");
		double withdrawAmount = scanner.nextDouble();
		if(withdrawAmount <= accountBalance) {
			accountBalance -= withdrawAmount;
			System.out.println("withdrawn amount "+withdrawAmount+" successfully.. avaliable amount is "+accountBalance);                                     
		}else {
			System.out.println("Insufficient funds");
		}
		scanner.close();
	}

}

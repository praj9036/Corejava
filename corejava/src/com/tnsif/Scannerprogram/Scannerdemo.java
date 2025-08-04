package com.tnsif.Scannerprogram;

import java.util.Scanner;

public class Scannerdemo {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your uid");
			 sc.nextInt();
			 
			 System.out.println("enter your name");
			sc.next();
		}
	}


}

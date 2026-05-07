package com.visitorApp.console;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Validation {
	
	public static String getVisitorEntry() {
		
		Scanner sc = new Scanner(System.in);
		
		String name;
		String phone;
		String purpose;
		
		// Name validation
		while(true) {
			
			System.out.println("Enter visitor name: ");
			name = sc.nextLine().trim();
			
			if(!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
				break;
			}
			
			else {
				System.err.println("Invalid name! Only alphabets allowed.");
			}
			
		}
		
		// Phone validation
		while(true) {
			
			System.out.println("Enter phone number: ");
			phone = sc.nextLine().trim();
			
			if(phone.matches("\\d{10}")) {
				break;
			}
			
			else {
				System.err.println("Phone number must be 10 digits!");
			}
			
		}
		
		// Purpose validation
		while(true) {
			
			System.out.println("Enter purpose: ");
			purpose = sc.nextLine().trim();
			
			if(!purpose.isEmpty()) {
				break;
			}
			
			else {
				System.err.println("Purpose cannot be empty!");
			}
			
		}
		
		// Timestamp generation
		
		DateTimeFormatter formatter =
				DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		
		String timestamp =
				LocalDateTime.now().format(formatter);
		
		return timestamp + " | " + name + " | " + phone + " | " + purpose;
		
	}

}
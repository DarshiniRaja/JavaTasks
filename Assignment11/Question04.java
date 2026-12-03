package com.java.collections.Assignment11;

import java.util.HashSet;

//4. A registration system should not allow duplicate email addresses.
//
//Question: Which collection should be used?

//Answer: HashSet
//
//Why?
//- Does not allow duplicate elements.
//- Uses hashing for efficient insertion and searching.
//- Does not maintain insertion order.
//- Allows only unique email addresses.
public class Question04 {

	public static void main(String[] args) {
		
		HashSet<String> emails = new HashSet<>();
		
		 // Adding 5 email records
        emails.add("arun@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("rahul@gmail.com");
        emails.add("divya@gmail.com");
        emails.add("kumar@gmail.com");

        System.out.println("Registered Emails: " + emails);

        // Adding duplicate email
        boolean result = emails.add("arun@gmail.com");

        if (result) {
            System.out.println("Email registered successfully");
        }
        else {
            System.out.println("Email already exists!");
        }

        // Checking email availability
        if (emails.contains("priya@gmail.com")) {
            System.out.println("Email already registered");
        }

	}

}

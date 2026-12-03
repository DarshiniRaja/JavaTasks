package com.java.collections.Assignment11;

import java.util.ArrayList;

// 1.Scenario: You are developing a student management application. 
// You need to store student marks, allow duplicate marks, and retrieve marks using an index.

// Question: Which collection would you use and why?

//
//Answer: ArrayList
//
//Why?
//- Allows duplicate elements.
//- Maintains insertion order.
//- Supports index-based access.
//- Dynamically grows when elements are added.
public class Question01 {

	public static void main(String[] args) {
		ArrayList<Integer> marks = new ArrayList<>();
		
		marks.add(10);
		marks.add(20);
		marks.add(30);
		marks.add(20);
		marks.add(50);
		
		System.out.println("Student Marks : ");
		
		
		for(int mark : marks) {
			System.out.print(mark + " ");
		}
		marks.add(30);
		System.out.println();
		System.out.println("After adding duplicates :" + marks);
	
		
	}

}

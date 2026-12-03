package com.java.collections.Assignment11;

import java.util.LinkedList;

// 2. Scenario: You are developing a music player. Users can add songs at the beginning, remove songs from the end, and navigate through songs.

//Question: Which collection is suitable?

//Answer: LinkedList
//
//Why?
//- Allows duplicate elements.
//- Maintains insertion order.
//- Supports adding elements at the beginning.
//- Supports removing elements from the end.
//- Supports navigation using iterators.

public class Question02 {

	public static void main(String[] args) {
		LinkedList<String> songs = new LinkedList<>();
		
		songs.add("Song A");
		songs.add("Song B");
		songs.add("Song C");
		
		System.out.println("Playlist : " + songs);
		
		songs.addFirst("New song");
		
		System.out.println("Playlist : " + songs);
		
		songs.removeLast();
		
		System.out.println("Playlist : " + songs);
	}

}

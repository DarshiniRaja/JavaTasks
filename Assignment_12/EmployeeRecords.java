package com.java.collections.Assignment_12;
import java.util.*;
//1.Scenario:
//A company maintains employee records. Each employee has a unique Employee ID and an Employee Name. When a new employee is added with an existing ID, the old employee name should be replaced.
//Questions:
//Which Map implementation will you use?
//Can duplicate keys be stored?
//What happens when the same key is inserted again?
public class EmployeeRecords {

    public static void main(String[] args) {

        HashMap<Integer, String> employees = new HashMap<>();

        // Adding 5 employee records
        employees.put(101, "Arun");
        employees.put(102, "Priya");
        employees.put(103, "Rahul");
        employees.put(104, "Divya");
        employees.put(105, "Kumar");

        System.out.println("Employee Records:");
        System.out.println(employees);

        // Inserting duplicate key
        employees.put(103, "Vijay");

        System.out.println("\nAfter Updating Employee ID 103:");

        System.out.println(employees);

    }
}
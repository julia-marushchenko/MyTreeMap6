/**
 *  Java program to create, modify, and display TreeMap.
 */

package com.mycollections;

import java.util.Map;
import java.util.TreeMap;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating TreeMap instance.
        Map<Double, Integer> myMap = new TreeMap<>();

        // Displaying myMap size.
        System.out.println("Size of myMap is: " + myMap.size()); // Output: Size of myMap is: 0

        // Displaying elements of myMap.
        System.out.println("MyMap: " + myMap); // Output: MyMap: {}

        // Adding elements to myMap.
        myMap.put(2.0, 1);
        myMap.put(1.9, 6);
        myMap.put(3.8, 7);
        myMap.put(4.2, 9);
        myMap.put(7.5, 5);
        myMap.put(4.3, 7);

        // Displaying myMap size.
        System.out.println("Size of myMap is: " + myMap.size()); // Output: Size of myMap is: 6

        // Displaying elements of myMap.
        System.out.println("MyMap: " + myMap); // Output: MyMap: {1.9=6, 2.0=1, 3.8=7, 4.2=9, 4.3=7, 7.5=5}

        // Delete elements with key 4.2.
        myMap.remove(4.2);

        // Displaying myMap size.
        System.out.println("Size of myMap is: " + myMap.size()); // Output: Size of myMap is: 5

        // Displaying elements of myMap.
        System.out.println("MyMap: " + myMap); // Output: MyMap: {1.9=6, 2.0=1, 3.8=7, 4.3=7, 7.5=5}

        // Deleting all elements from myMap.
        myMap.clear();

        // Displaying myMap size.
        System.out.println("Size of myMap is: " + myMap.size()); // Output: Size of myMap is: 0

        // Displaying elements of myMap.
        System.out.println("MyMap: " + myMap); // Output: MyMap: {}

    }
}
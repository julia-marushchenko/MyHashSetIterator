/**
 *  Java program to use iterator of HashSet<>.
 */

package com.mycollections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating HashSet with strings.
        HashSet<String> mySet = new HashSet<>();

        // Adding elements to mySet.
        mySet.add("Portugal");
        mySet.add("Germany");
        mySet.add("Spain");
        mySet.add("Greece");
        mySet.add("France");

        // Creating an iterator.
        Iterator<String> iterator = mySet.iterator();

        // Iterating through mySet and printing elements to console.
        while (iterator.hasNext()) {

            // Printing the current value.
            System.out.println(iterator.next());

        }
    }
}
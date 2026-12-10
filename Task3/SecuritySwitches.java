/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tak3projectalgo;

/**
 *
 * @author LCQ
 */

import java.util.ArrayList;

public class SecuritySwitches {
    
     public static SwitchResult turnOffSwitches(int n) {
         if (n < 1) {
    throw new IllegalArgumentException(
        "Number of switches must be positive");
}

        // Base Case
        if (n == 1) {
            ArrayList<Integer> toggles = new ArrayList<>();  //this new will make an array for the base case only 
            toggles.add(0);

            return new SwitchResult(1, toggles);
        }

        // Decrease and Conquer
        SwitchResult previous = turnOffSwitches(n - 1);

        ArrayList<Integer> toggles = new ArrayList<>(); // it will make a list for every n to use it the next n

        // If n is odd, toggle the new switch first
        if (n % 2 != 0) {
            toggles.add(n - 1);
        }

        // Construct the new toggle sequence
        for (int x : previous.toggles) {
            toggles.add(x);
            toggles.add(n - 1);  // add the new switch to the list of previos n (constant = the no. of last switch)
        }

        int minMoves = toggles.size();

        return new SwitchResult(minMoves, toggles);
}
}

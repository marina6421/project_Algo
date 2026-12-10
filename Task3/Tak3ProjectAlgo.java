/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tak3projectalgo;

/**
 *
 * @author LCQ
 */

import java.util.Scanner;
// This class allow the user to enter the no. of switches and there is another class for fixed test cases

public class Tak3ProjectAlgo {
    
    // Test function
     public static void test(int n) {

        SwitchResult result = SecuritySwitches.turnOffSwitches(n);

        System.out.println("Input: " + n);
        System.out.println("Minimum Moves: " + result.minMoves);
        System.out.println("Toggle Sequence: " + result.toggles);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of switches: ");
        int n = input.nextInt();

        
        SwitchResult result = SecuritySwitches.turnOffSwitches(n);

        System.out.println("Minimum Moves: " + result.minMoves);
        System.out.println("Toggle Sequence: " + result.toggles);
    }    }


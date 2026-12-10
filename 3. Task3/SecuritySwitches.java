/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tak3projectalgo;

/**
 *
 * @author LCQ
 */

//this class for test cases 
//Run the file (not the whole project)
public class SecuritySwitchesTest {
    public static void main(String[] args) {

        test(1);
        test(2);
        test(3);
        test(4);
    }

    public static void test(int n) {

        SwitchResult result = SecuritySwitches.turnOffSwitches(n);

        System.out.println("Input: " + n);
        System.out.println("Minimum Moves: " + result.minMoves);
        System.out.println("Toggle Sequence: " + result.toggles);
        System.out.println();
    }
}

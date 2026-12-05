/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.killing_squares;
/**
 *
 * @author mm
 */

// Main class: runs the algorithm and displays the results
public class Main2 {

    public static void main(String[] args) {

        int n = 4;

        // Call the algorithm
        Result result = Killing_Squares.breakAllSquaresCode(n);

        System.out.println(
            "Minimum removals: " + result.dp[n]
        );

        System.out.println(
            "Removed toothpicks: " + result.removedToothpicks
        );


        System.out.println("\nDP table:");

        for (int m = 1; m <= n; m++) {
            System.out.println(
                "dp[" + m + "] = " + result.dp[m]
            );
        }


        System.out.println("\nSolution table:");

        for (int m = 1; m <= n; m++) {
            System.out.println(
                "solution[" + m + "] = " + result.solution.get(m)
            );
        }
    }
}

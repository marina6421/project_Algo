/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.killing_squares;

import java.util.List;

/**
 *
 * @author mm
 */
public class Result {
    List<Coordinate> removedToothpicks;
    int[] dp; //minimum number of removals for each grid size.
    List<List<Coordinate>> solution;

    Result(List<Coordinate> removedToothpicks,
           int[] dp,
           List<List<Coordinate>> solution) {

        this.removedToothpicks = removedToothpicks;
        this.dp = dp;
        this.solution = solution;
    }
}
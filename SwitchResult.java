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
// to make the function able to return 2 values
public class SwitchResult {
    int minMoves;
    ArrayList<Integer> toggles;
    
    
    public SwitchResult(int minMoves, ArrayList<Integer> toggles) {
        this.minMoves = minMoves;
        this.toggles = toggles;
    } 
}

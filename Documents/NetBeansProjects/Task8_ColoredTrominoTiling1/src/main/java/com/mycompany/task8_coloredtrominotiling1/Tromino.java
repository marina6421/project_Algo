/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task8_coloredtrominotiling1;

/**
 *
 * @author lenovo
 */
import java.util.ArrayList;


public class Tromino {
     int id;
    ArrayList<Cell> cells;
    int color = -1;

    public Tromino(int id) {
        this.id = id;
        cells = new ArrayList<>();
    }

    public void addCell(Cell cell) {
        cells.add(cell);
    }
}


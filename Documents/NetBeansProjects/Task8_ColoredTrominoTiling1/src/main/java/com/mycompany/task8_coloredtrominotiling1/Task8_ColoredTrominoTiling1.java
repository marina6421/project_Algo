/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.task8_coloredtrominotiling1;

/**
 *
 * @author lenovo
 */
import java.util.*;
public class Task8_ColoredTrominoTiling1 {

    // Required signature: tileTromino(n, missingRow, missingCol) -> Tromino[]
    // Returns the colored tiles, or null if no valid 3-coloring was found.
    public static ArrayList<Tromino> tileTromino(int n, int missingRow, int missingCol) {
        int size = 1 << n;

        Tiling tiling = new Tiling(size);                       // Divide and Conquer
        tiling.tileBoard(0, 0, size, missingRow, missingCol);

        DCColoring coloring = new DCColoring(tiling.getTiles(), tiling.getBoard());  // Divide and Conquer coloring
        if (!coloring.colorTiles(0)) return null;

        lastBoard = tiling.getBoard();
        lastColoring = coloring;
        return tiling.getTiles();
    }

    static int[][] lastBoard;
    static DCColoring lastColoring;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n (2 <= n <= 10): ");
        int n = input.nextInt();

        // n > 1.
        if (n < 2 || n > 10) {
            System.out.println("Invalid n! (must satisfy 2 <= n <= 10)");
            return;
        }

        int size = 1 << n;

        System.out.print("Enter missing row (0-" + (size - 1) + "): ");
        int missingRow = input.nextInt();

        System.out.print("Enter missing column (0-" + (size - 1) + "): ");
        int missingCol = input.nextInt();

        if (missingRow < 0 || missingRow >= size ||
            missingCol < 0 || missingCol >= size) {
            System.out.println("Invalid position!");
            return;
        }

        ArrayList<Tromino> tiles = tileTromino(n, missingRow, missingCol);

        if (tiles == null) {
            System.out.println("No valid 3-coloring found.");
        } else {
            System.out.println("\nTiling Completed!");
            System.out.println("Number of Trominoes: " + tiles.size());
            if (size <= 32) TrominoPrinter.printBoard(lastBoard, tiles, lastColoring);
            TrominoPrinter.print(tiles, lastColoring);
        }
        input.close();
    }
}

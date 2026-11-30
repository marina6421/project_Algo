/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algotask2;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Nouran
 */
public class DominoTiling {
    private static int N;
    private static boolean[][] covered;
    private static List<Cell> placed = new ArrayList<>();
    
    //is this place inside the board?
    public static boolean inside(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < N;
    }
    
    public static boolean backTrack(int pos){
        //searching for the first uncovered slot
        while(pos < N*N && covered[pos/N][pos%N]){
            pos++;
        }
        // reached the end of the board = Done
        if(pos == N*N) return true;
        
        int r = pos/N;
        int c = pos%N;
        // trying to place a horizontal domino
        if(inside(r, c+1) && !covered[r][c+1]){
            covered[r][c] = true;
            covered[r][c+1] = true;
            placed.add(new Cell(r, c));
            placed.add(new Cell(r, c+1));
            if(backTrack(pos++)) return true; // when we fail to place another domino we remove the last added domino
            placed.remove(placed.size() - 1); // then try again
            placed.remove(placed.size() - 1);
            covered[r][c] = false;
            covered[r][c+1] = false;
            
        }
        // trying a vertical domino
        if(inside(r+1, c) && !covered[r+1][c]){
            covered[r][c] = true;
            covered[r+1][c] = true;
            placed.add(new Cell(r, c));
            placed.add(new Cell(r+1, c));
            if(backTrack(pos++)) return true;
            placed.remove(placed.size() - 1);
            placed.remove(placed.size() - 1);
            covered[r][c] = false;
            covered[r+1][c] = false;
            
        }
        
        //failed to place either a vertical or a horizontal = failure
        return false;
    }
    
    public static TilingResult tileDominoes(int n, Cell missing1, Cell missing2) {
        TilingResult res = new TilingResult(false, new ArrayList<>());
        N = n;
        placed.clear();
        covered = new boolean[Math.max(n, 0)][Math.max(n, 0)]; // negative inputs get treated as 0
 
        // Rejecting sure to fail inputs
        if (n < 2) return res;
        if (!inside(missing1.first, missing1.second) ||
            !inside(missing2.first, missing2.second) || missing1.equals(missing2)) // both are the same cell or outside the board
            return res;
 
        //
        int col1 = (missing1.first + missing1.second) % 2;
        int col2 = (missing2.first + missing2.second) % 2;
        if (col1 == col2 || (n * n - 2) % 2 != 0) return res; // both are the same color or remaining cells are not even
 
        covered[missing1.first][missing1.second] = true;
        covered[missing2.first][missing2.second] = true;
 
        res.possible = backTrack(0);
        if (res.possible) res.dominoes = new ArrayList<>(placed);
        return res;
    }
    
    public static void printResult(int n, Cell m1, Cell m2, TilingResult res) {
        System.out.print("n = " + n + ", missing1 = (" + m1.first + "," + m1.second
                + "), missing2 = (" + m2.first + "," + m2.second + ")\n");
        System.out.print("possible: " + (res.possible ? "true" : "false") + "\n");
        if (!res.possible) {
            System.out.print("-------------------------------------\n");
            return;
        }
 
        // Drawing the board(each domino gets its own letter or number and missing squares are 'X')
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++) board[r][c] = '.';
        board[m1.first][m1.second] = 'X';
        board[m2.first][m2.second] = 'X';
        final String letters =
                "ABCDEFGHIJKLMNOPQRSTUVWYZabcdefghijklmnopqrstuvwxyz0123456789";
        for (int i = 0; i < res.dominoes.size(); i += 2) {
            char ch = letters.charAt((i / 2) % letters.length()); // same letter for both cells of the same domino
            board[res.dominoes.get(i).first][res.dominoes.get(i).second] = ch;
            board[res.dominoes.get(i + 1).first][res.dominoes.get(i + 1).second] = ch;
        }
        StringBuilder out = new StringBuilder();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) out.append(board[r][c]).append(' ');
            out.append("\n");
        }
        out.append("-------------------------------------\n");
        System.out.print(out);
    }
}

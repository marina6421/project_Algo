/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task8_coloredtrominotiling1;

/**
 *
 * @author lenovo
 */
import java.util.*;

// Divide-and-Conquer 3-coloring that follows the same recursion as Tiling.
// Tile ids of a sub-board are contiguous: [start, start + (size^2-1)/3),
// where `start` is the central tromino and the 4 quadrants follow in order.
public class DCColoring {

    String[] colors = {"Blue", "Yellow", "Green"};
    ArrayList<Tromino> tiles;
    int[][] board;

    static final int[][] PERMS = {
        {0,1,2},{0,2,1},{1,0,2},{1,2,0},{2,0,1},{2,1,0}
    };

    public DCColoring(ArrayList<Tromino> tiles, int[][] board) {
        this.tiles = tiles;
        this.board = board;
    }

    public boolean colorTiles(int unused) {
        return solve(0, 0, 0, board.length);
    }

    private boolean solve(int start, int top, int left, int size) {
        // Base case: one tromino
        if (size == 2) {
            tiles.get(start).color = 0;
            return true;
        }

        int half = size / 2;
        int per = (half * half - 1) / 3;
        int total = (size * size - 1) / 3;
        int[] rowOff = {0, 0, half, half};
        int[] colOff = {0, half, 0, half};

        // Divide + Conquer: color each quadrant independently
        for (int q = 0; q < 4; q++) {
            if (!solve(start + 1 + q * per, top + rowOff[q], left + colOff[q], half)) {
                return false;
            }
        }

        // Combine: collect touching pairs between different groups
        // group 0..3 = quadrants, group 4 = central tromino
        // Only the band around the two middle lines can contain such pairs
        // (the 4-wide band also covers the squares around the central tromino).
        ArrayList<int[]> pairs = new ArrayList<>();
        for (int r = top; r < top + size; r++) {
            boolean nearRow = r >= top + half - 2 && r <= top + half + 1;
            int cFrom = nearRow ? left : left + half - 2;
            int cTo = nearRow ? left + size - 1 : left + half + 1;
            for (int c = cFrom; c <= cTo; c++) {
                for (int k = 0; k < 2; k++) {
                    int nr = r + (k == 1 ? 1 : 0);
                    int nc = c + (k == 0 ? 1 : 0);
                    if (nr >= top + size || nc >= left + size) continue;
                    int a = board[r][c], b = board[nr][nc];
                    if (a < start || a >= start + total || b < start || b >= start + total) continue;
                    if (a == b) continue;
                    int ga = group(a, start, per), gb = group(b, start, per);
                    if (ga == gb) continue;
                    pairs.add(new int[]{a, b, ga, gb});
                }
            }
        }

        // Try the 6 color permutations of quadrants 1..3 (quadrant 0 is fixed)
        for (int p1 = 0; p1 < 6; p1++)
        for (int p2 = 0; p2 < 6; p2++)
        for (int p3 = 0; p3 < 6; p3++) {
            int[][] perm = {PERMS[0], PERMS[p1], PERMS[p2], PERMS[p3]};
            boolean ok = true;
            boolean[] used = new boolean[3];

            for (int[] pr : pairs) {
                int ga = pr[2], gb = pr[3];
                if (ga < 4 && gb < 4) {
                    int ca = perm[ga][tiles.get(pr[0]).color];
                    int cb = perm[gb][tiles.get(pr[1]).color];
                    if (ca == cb) { ok = false; break; }
                } else if (ga == 4) {
                    used[perm[gb][tiles.get(pr[1]).color]] = true;
                } else {
                    used[perm[ga][tiles.get(pr[0]).color]] = true;
                }
            }
            if (!ok) continue;

            int centralColor = -1;
            for (int col = 0; col < 3; col++) {
                if (!used[col]) { centralColor = col; break; }
            }
            if (centralColor == -1) continue;

            // Apply the permutations to the tiles of each quadrant
            for (int q = 0; q < 4; q++) {
                for (int t = start + 1 + q * per; t < start + 1 + (q + 1) * per; t++) {
                    tiles.get(t).color = perm[q][tiles.get(t).color];
                }
            }
            tiles.get(start).color = centralColor;
            return true;
        }
        return false;
    }

    private int group(int id, int start, int per) {
        if (id == start) return 4;
        return (id - start - 1) / per;
    }

    public String getColor(int color) {
        return colors[color];
    }
}


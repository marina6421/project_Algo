/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package den.task4;
import java.util.ArrayList;
import java.util.Arrays;
/**
 *
 * @author Admin
 */
import java.util.ArrayList;
import java.util.Arrays;

public class Task4{

    public static char[] colorPoints(int n, int[][] pts) {
        ArrayList<Point> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new Point(pts[i][0], pts[i][1]));
        }
        ColoredPoints cp = new ColoredPoints(list);
        return cp.color();
    }

  
    public static void printGrid(int[][] pts, char[] colors) {
        int maxX = 0;
        int maxY = 0;
        for (int[] p : pts) {
            if (p[0] > maxX) maxX = p[0];
            if (p[1] > maxY) maxY = p[1];
        }

        // الشبكة كلها فاضية في الأول
        char[][] grid = new char[maxY + 1][maxX + 1];
        for (int y = 0; y <= maxY; y++) {
            for (int x = 0; x <= maxX; x++) {
                grid[y][x] = '.';
            }
        }

       
        for (int i = 0; i < pts.length; i++) {
            grid[pts[i][1]][pts[i][0]] = colors[i];
        }

     
        System.out.print("      ");
        for (int x = 0; x <= maxX; x++) {
            System.out.print(x + " ");
        }
        System.out.println(" (x)");

      
        for (int y = 0; y <= maxY; y++) {
            System.out.print("y=" + y + "   ");
            for (int x = 0; x <= maxX; x++) {
                System.out.print(grid[y][x] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Test 1
        int[][] t1 = {{0,0},{0,1},{1,0},{1,1}};
        char[] r1 = colorPoints(4, t1);
        System.out.println("Test 1");
        System.out.println("Input : " + Arrays.deepToString(t1));
        System.out.println("Output: " + Arrays.toString(r1));
        printGrid(t1, r1);
        System.out.println();

        // Test 2
        int[][] t2 = {{0,0},{0,2},{1,0},{3,2},{3,5}};
        char[] r2 = colorPoints(5, t2);
        System.out.println("Test 2");
        System.out.println("Input : " + Arrays.deepToString(t2));
        System.out.println("Output: " + Arrays.toString(r2));
        printGrid(t2, r2);
        System.out.println();

        // Test 3
        int[][] t3 = {{0,0},{1,0},{2,0},{0,1},{1,1},{2,1},{0,2},{1,2},{2,2}};
        char[] r3 = colorPoints(9, t3);
        System.out.println("Test 3");
        System.out.println("Input : " + Arrays.deepToString(t3));
        System.out.println("Output: " + Arrays.toString(r3));
        printGrid(t3, r3);
        
        
        
        // Test 4 (big)
        int[][] t4 = {
            {0,0},{1,0},{2,0},{3,0},{4,0},
            {0,1},{2,1},{3,1},{4,1},
            {1,2},{2,2},{4,2},
            {0,3},{1,3},{2,3},{3,3},
            {0,4},{2,4},{3,4},{4,4}
        };
        char[] r4 = colorPoints(20, t4);
        System.out.println("Test 4");
        System.out.println("Input : " + Arrays.deepToString(t4));
        System.out.println("Output: " + Arrays.toString(r4));
        printGrid(t4, r4);
    }
}
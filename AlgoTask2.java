/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algotask2;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Nouran
 */
public class AlgoTask2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Test> tests = new ArrayList<>();
        tests.add(new Test(2, new Cell(0, 0), new Cell(0, 1)));  // even board, opposite colors = possible
        tests.add(new Test(4, new Cell(0, 0), new Cell(3, 2)));  // even board, opposite colors = possible
        tests.add(new Test(5, new Cell(0, 0), new Cell(0, 1)));  // odd board = impossible
        tests.add(new Test(4, new Cell(0, 0), new Cell(1, 1)));  // even board, same color = impossible
 
        System.out.print("      Built-in tests      \n");
        for (Test t : tests) DominoTiling.printResult(t.n, t.a, t.b, DominoTiling.tileDominoes(t.n, t.a, t.b));
 
        //Custom inputs
        System.out.print("\nEnter: n r1 c1 r2 c2 \n");
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int r1 = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int c1 = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int r2 = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int c2 = sc.nextInt();
            Cell a = new Cell(r1, c1), b = new Cell(r2, c2);
            DominoTiling.printResult(n, a, b, DominoTiling.tileDominoes(n, a, b));
        }
        sc.close();
    }
    }
    
//Time complexity = O(2^((n^2)/2))
//Space complexity = O(n^2)

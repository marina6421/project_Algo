/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package den.task4;
import java.util.ArrayList;
/**
 *
 * @author Admin
 */


public class ColoredPoints {
    private ArrayList<Point> points;
    private ArrayList<Integer> colX = new ArrayList<>();   
    private ArrayList<Integer> rowY = new ArrayList<>();   
    private int numCols;
    private int numRows;

    public ColoredPoints(ArrayList<Point> points) {
        this.points = points;

        for (Point p : points) {
            if (!colX.contains(p.getX())) colX.add(p.getX());
            if (!rowY.contains(p.getY())) rowY.add(p.getY());
        }
        numCols = colX.size();
        numRows = rowY.size();
    }

   
    private int balance(int x) {
        int b = 0;
        for (Point p : points) {
            if (p.getX() == x) {
                if (p.getColor() == Color.WHITE) b++;
                else b--;
            }
        }
        return b;
    }

   
    private boolean swap(Point p) {
        for (Point q : points) {
            if (q.getY() == p.getY() && q.getColor() != p.getColor()) {
                Color temp = p.getColor();
                p.setColor(q.getColor());
                q.setColor(temp);
                return true;
            }
        }
        return false;
    }

    
    private void colorRows() {
        Color t = Color.BLACK;

        for (int i = 0; i < numRows; i++) {
            int y = rowY.get(i);
            int count = 0;
            for (Point p : points) {
                if (p.getY() == y) count++;
            }

            int half = (count + 1) / 2;     
            int k = 0;
            for (Point p : points) {
                if (p.getY() == y) {
                    if (k < half) {
                        p.setColor(t);
                    } else {
                        if (t == Color.BLACK) p.setColor(Color.WHITE);
                        else p.setColor(Color.BLACK);
                    }
                    k++;
                }
            }

           
            if (t == Color.BLACK) t = Color.WHITE;
            else t = Color.BLACK;
        }
    }

    public char[] color() {
        colorRows();

        boolean s = false;                  
        while (!s) {
            s = true;

            for (int i = 0; i < numCols; i++) {
                int x = colX.get(i);
                while (Math.abs(balance(x)) >= 2) {
                    int b = balance(x);

                    for (Point p : points) {
                        if (p.getX() != x) continue;
                        if ((b > 0 && p.getColor() == Color.WHITE)
                         || (b < 0 && p.getColor() == Color.BLACK)) {

                            if (!swap(p)) p.flip();   
                            s = false;                
                            break;                   
                        }
                    }
                }
            }
        }

        char[] result = new char[points.size()];
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i).getColor() == Color.BLACK) result[i] = 'B';
            else result[i] = 'W';
        }
        return result;
    }
}

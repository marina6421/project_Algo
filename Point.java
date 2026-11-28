
package den.task4;
 

/**
 *
 * @author Admin
 */
public class Point {
    private int x;
    private int y;
    private Color color;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
        this.color = Color.BLACK;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    
    public void flip() {
        if (color == Color.BLACK) color = Color.WHITE;
        else color = Color.BLACK;
    }
}
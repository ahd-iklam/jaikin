import java.awt.Color;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Chaikin's Algorithm");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        Panel panel = new Panel();
        panel.setBackground(Color.BLACK);
        frame.setContentPane(panel); // places the panel inside the window.
    }
}

class Point {

    private final int x, y; //  can’t change after creation.

    public Point(int x, int y) { // sets coordinates.
        this.x = x;
        this.y = y;
    }
    public int getX(){return this.x;}
    public int getY(){return this.y;}
    
}


import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Panel extends JPanel {

    boolean check_point = false;
    boolean animation = false;
    List<Point> points = new ArrayList<>();
    List<Point> smoothPoints = new ArrayList<>();
    int iteration = 0;
    final int maxIteration = 7;

    public Panel() {
        setFocusable(true); // Permet de recevoir le focus clavier
        requestFocusInWindow();
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!check_point) {
                    int x = e.getX();
                    int y = e.getY();
                    Point point = new Point(x, y);
                    points.add(point);
                    repaint();
                }

            }
        });

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                } else if (e.getKeyCode() == KeyEvent.VK_C) {
                    points.clear();
                    check_point = false;
                    animation = false;
                    iteration = 0;

                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && points.size() > 1 && !animation) {
                    check_point = true;
                    iteration = 0;
                    smoothPoints = new ArrayList<>(points);
                    timer.start();
                    animation = true;
                }
                repaint();
            }
        });
    }

    Timer timer = new Timer(900, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (iteration < maxIteration) {
                smoothPoints = applyChaikin(smoothPoints);
                iteration++;
                repaint();
            } else {
                smoothPoints = new ArrayList<>(points);
                iteration = 0;
                repaint();
            }
        }
    });

    private List<Point> applyChaikin(List<Point> input) {
        List<Point> result = new ArrayList<>();
        if (input.size() < 2) {
            return input;
        }

        result.add(input.get(0));

        for (int i = 0; i < input.size() - 1; i++) {
            Point p0 = input.get(i);
            Point p1 = input.get(i + 1);

            int qx = (int) (0.75 * p0.getX() + 0.25 * p1.getX());
            int qy = (int) (0.75 * p0.getY() + 0.25 * p1.getY());

            int rx = (int) (0.25 * p0.getX() + 0.75 * p1.getX());
            int ry = (int) (0.25 * p0.getY() + 0.75 * p1.getY());

            result.add(new Point(qx, qy));
            result.add(new Point(rx, ry));
        }

        result.add(input.get(input.size() - 1));  // Optionnel
        return result;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.CYAN);
        for (Point point : points) {
            g.fillOval(point.getX() - 4, point.getY() - 3, 6, 6);
        }
        if (check_point) {
            g.setColor(Color.WHITE);
            for (int i = 0; i < smoothPoints.size() - 1; i++) {
                Point p1 = smoothPoints.get(i);
                Point p2 = smoothPoints.get(i + 1);
                g.drawLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
            }
        }
    }
}

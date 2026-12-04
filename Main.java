package com.mycompany.killing_squares;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class Main {

    static class GridPanel extends JPanel {

        private int n = 3;
        private final Set<String> removed = new HashSet<>();
        private boolean showRemoved = true;

        void setData(int n, List<Coordinate> list) {
            this.n = n;
            removed.clear();
            for (Coordinate p : list) {
                removed.add(p.row + "," + p.col);
            }
            repaint();
        }

        void setShowRemoved(boolean show) {
            this.showRemoved = show;
            repaint();
        }

        private void drawToothpick(Graphics2D g2, int x1, int y1, int x2, int y2,
                                   boolean isRemoved, float w) {
            if (isRemoved) {
                if (showRemoved) {
                    g2.setColor(new Color(220, 60, 60, 170));
                    g2.setStroke(new BasicStroke(Math.max(2f, w / 3f), BasicStroke.CAP_BUTT,
                            BasicStroke.JOIN_MITER, 10f, new float[]{7f, 7f}, 0f));
                    g2.drawLine(x1, y1, x2, y2);
                }
                return;
            }
            g2.setColor(new Color(110, 70, 30));
            g2.setStroke(new BasicStroke(w + 3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(x1, y1, x2, y2);
            g2.setColor(new Color(222, 184, 120));
            g2.setStroke(new BasicStroke(w, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(x1, y1, x2, y2);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int margin = 40;
            int cell = Math.max(10, Math.min(getWidth() - 2 * margin, getHeight() - 2 * margin) / n);
            int size = cell * n;
            int x0 = (getWidth() - size) / 2;
            int y0 = (getHeight() - size) / 2;
            float w = Math.max(3f, cell / 9f);

            // light cell background
            g2.setColor(new Color(245, 250, 255));
            g2.fillRect(x0, y0, size, size);

            // horizontal toothpicks: key (2r, 2c+1)
            for (int r = 0; r <= n; r++) {
                for (int c = 0; c < n; c++) {
                    boolean rem = removed.contains((2 * r) + "," + (2 * c + 1));
                    drawToothpick(g2, x0 + c * cell, y0 + r * cell,
                            x0 + (c + 1) * cell, y0 + r * cell, rem, w);
                }
            }

            // vertical toothpicks: key (2r+1, 2c)
            for (int r = 0; r < n; r++) {
                for (int c = 0; c <= n; c++) {
                    boolean rem = removed.contains((2 * r + 1) + "," + (2 * c));
                    drawToothpick(g2, x0 + c * cell, y0 + r * cell,
                            x0 + c * cell, y0 + (r + 1) * cell, rem, w);
                }
            }

            // grid points
            int d = Math.round(w * 1.6f);
            g2.setColor(new Color(60, 60, 70));
            for (int r = 0; r <= n; r++) {
                for (int c = 0; c <= n; c++) {
                    g2.fillOval(x0 + c * cell - d / 2, y0 + r * cell - d / 2, d, d);
                }
            }
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            GridPanel panel = new GridPanel();
            panel.setBackground(Color.WHITE);
            panel.setPreferredSize(new Dimension(700, 700));

            JLabel status = new JLabel();
            status.setFont(new Font("SansSerif", Font.BOLD, 14));

            JSpinner spinner = new JSpinner(new SpinnerNumberModel(6, 1, 30, 1));
            JCheckBox ghost = new JCheckBox("Show removed toothpicks (dashed red)", true);

            Runnable refresh = () -> {
                int n = (Integer) spinner.getValue();
                List<Coordinate> removed = Killing_Squares.breakAllSquares(n);
                panel.setData(n, removed);
                int formula = (n == 1) ? 1 : (n * n + 1) / 2 + 1;
                status.setText("n = " + n + "   removed = " + removed.size()
                        + "   formula = " + formula);
            };

            spinner.addChangeListener(e -> refresh.run());
            ghost.addActionListener(e -> panel.setShowRemoved(ghost.isSelected()));

            JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
            top.add(new JLabel("Board size n:"));
            top.add(spinner);
            top.add(ghost);
            top.add(status);

            JFrame frame = new JFrame("Killing Squares");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.add(top, BorderLayout.NORTH);
            frame.add(panel, BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            refresh.run();
        });
    }
}
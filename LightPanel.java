package trafficlightsimulation;

import javax.swing.*;
import java.awt.*;

public class LightPanel extends JPanel {

    public Timer timer;
    int second = 0;
    private JLabel label;

    private static final int LEVEL_RED = 10;
    private static final int LEVEL_YELLOW = 13;
    private static final int LEVEL_GREEN = 20;

    LightPanel(JLabel label) {
        this.label = label;
        updateLabel();

        timer = new Timer(1000, e -> {
            second++;
            if (second >= LEVEL_GREEN) {
                second = 0;
            }
            updateLabel();
            repaint();
        });
        timer.start();
    }

    private void updateLabel() {
        if (second < LEVEL_RED) {
            label.setText("Red: " + (LEVEL_RED - second));
        } else if (second < LEVEL_YELLOW) {
            label.setText("Yellow: " + (LEVEL_YELLOW - second));
        } else {
            label.setText("Green: " + (LEVEL_GREEN - second));
        }
    }

    public void restartCycle() {
        second = 0;
        updateLabel();
        timer.restart();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (second < LEVEL_RED) {
            turnOnRed(g);
        } else if (second < LEVEL_YELLOW) {
            turnOnYellow(g);
        } else {
            turnOnGreen(g);
        }
    }

    private void turnOnGreen(Graphics g) {
        initBackground(g);
        g.setColor(Color.red.darker().darker());
        g.fillOval(110, 110, 30, 30);
        g.setColor(Color.yellow.darker().darker());
        g.fillOval(110, 150, 30, 30);
        g.setColor(Color.green.brighter());
        g.fillOval(110, 190, 30, 30);
    }

    private void turnOnYellow(Graphics g) {
        initBackground(g);
        g.setColor(Color.red.darker().darker());
        g.fillOval(110, 110, 30, 30);
        g.setColor(Color.yellow.brighter());
        g.fillOval(110, 150, 30, 30);
        g.setColor(Color.green.darker().darker());
        g.fillOval(110, 190, 30, 30);
    }

    private void turnOnRed(Graphics g) {
        initBackground(g);
        g.setColor(Color.red.brighter());
        g.fillOval(110, 110, 30, 30);
        g.setColor(Color.yellow.darker().darker());
        g.fillOval(110, 150, 30, 30);
        g.setColor(Color.green.darker().darker());
        g.fillOval(110, 190, 30, 30);
    }

    private void initBackground(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        g.fillRect(100, 100, 50, 130);
    }
}

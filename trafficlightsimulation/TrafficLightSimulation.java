package trafficlightsimulation;

import javax.swing.*;

public class TrafficLightSimulation {

    public static void main(String[] args) {
        JFrame f = new JFrame("Traffic Light");
        JLabel l = new JLabel("");
        LightPanel p = new LightPanel(l);
        JButton restart = new JButton("Restart");

        restart.addActionListener(e -> {
            p.restartCycle();
        });

        p.add(restart);
        p.add(l);
        f.add(p);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(400, 500);
        f.setVisible(true);
    }
}

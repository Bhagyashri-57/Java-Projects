
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class TrafficSignalGUI extends JFrame {

    private int signal = 0;

    private JLabel message;
    private TrafficLightPanel lightPanel;

    public TrafficSignalGUI() {

        setTitle("Smart Traffic Signal System");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel(
                "SMART TRAFFIC SIGNAL SYSTEM",
                JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(new Color(30, 60, 100));

        add(heading, BorderLayout.NORTH);

        lightPanel = new TrafficLightPanel();
        add(lightPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setLayout(new GridLayout(2, 1, 5, 10));

        message = new JLabel(
                "PRESS A BUTTON TO START",
                JLabel.CENTER);

        message.setFont(new Font("Arial", Font.BOLD, 20));
        message.setForeground(Color.BLACK);

        bottomPanel.add(message);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton redButton = new JButton("RED");
        JButton yellowButton = new JButton("YELLOW");
        JButton greenButton = new JButton("GREEN");

        redButton.setBackground(Color.RED);
        yellowButton.setBackground(Color.YELLOW);
        greenButton.setBackground(Color.GREEN);

        redButton.setForeground(Color.WHITE);
        yellowButton.setForeground(Color.BLACK);
        greenButton.setForeground(Color.BLACK);

        redButton.addActionListener(e -> changeSignal(1));
        yellowButton.addActionListener(e -> changeSignal(2));
        greenButton.addActionListener(e -> changeSignal(3));

        buttonPanel.add(redButton);
        buttonPanel.add(yellowButton);
        buttonPanel.add(greenButton);

        bottomPanel.add(buttonPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void changeSignal(int value) {

        signal = value;

        if (signal == 1) {
            message.setText("STOP! WAIT FOR GREEN LIGHT");
            message.setForeground(Color.RED);
        }
        else if (signal == 2) {
            message.setText("GET READY! WAIT FOR GREEN");
            message.setForeground(new Color(180, 130, 0));
        }
        else if (signal == 3) {
            message.setText("GO! YOU CAN MOVE");
            message.setForeground(new Color(0, 150, 0));
        }

        lightPanel.repaint();
    }

    class TrafficLightPanel extends JPanel {

        TrafficLightPanel() {
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(Color.DARK_GRAY);
            g2.fillRoundRect(165, 15, 150, 390, 30, 30);

            g2.setColor(signal == 1 ? Color.RED : Color.GRAY);
            g2.fillOval(205, 40, 70, 70);

            // Yellow light
            g2.setColor(signal == 2 ? Color.YELLOW : Color.GRAY);
            g2.fillOval(205, 160, 70, 70);

            g2.setColor(signal == 3 ? Color.GREEN : Color.GRAY);
            g2.fillOval(205, 280, 70, 70);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TrafficSignalGUI();
        });
    }
}

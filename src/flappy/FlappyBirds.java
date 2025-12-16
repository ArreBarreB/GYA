package flappy;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class FlappyBirds {
    private JLabel label;
    private JButton startButton;
    private FlappyPlayField playField;



    public FlappyBirds() {
        JFrame frame = new JFrame();
        frame.setLayout(new BorderLayout());
        JLabel header = new JLabel("FLAPPY BIRD");
        header.setFont(new Font("Monospaced",Font.BOLD,100));
        header.setForeground(Color.BLUE);

        frame.add(header, BorderLayout.NORTH);
        frame.add(getInfoPanel(), BorderLayout.EAST);

        playField = new FlappyPlayField(this);
        frame.add(playField, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JPanel labelPanel = new JPanel(new FlowLayout());
        startButton = new JButton("Starta");
        buttonPanel.add(startButton);
        label = new JLabel("Kör");
        label.setFont(new Font(null, Font.PLAIN,60));
        label.setForeground(Color.green);
        labelPanel.add(label);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);
        bottomPanel.add(labelPanel, BorderLayout.WEST);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        startButton.addActionListener(e -> {
            startButton.setEnabled(false);
            playField.start();
        });

        frame.pack();
        frame.setLocationRelativeTo(null); // Hamnar i mitten
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    private JPanel getInfoPanel() {
        JPanel panel =new JPanel();
        Font font = new Font(null,Font.PLAIN, 40);
        // Placerar allt lodrätt:
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Arvid");
        nameLabel.setFont(font);
        panel.add(nameLabel);
        JLabel pointsLabel = new JLabel("0 P");
        pointsLabel.setFont(font);
        panel.add(pointsLabel);
        JLabel timeLabel = new JLabel("Time: ");
        timeLabel.setFont(font);
        panel.add(timeLabel);

        return panel;
    }

    public void gameOver() {
        label.setText("G A M E  O V E R");
        startButton.setEnabled(true);
    }


    public static void main(String[] args) {
        new FlappyBirds();
    }
}

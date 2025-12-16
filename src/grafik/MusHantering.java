package grafik;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MusHantering {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setLayout(new FlowLayout(FlowLayout.CENTER,80,80));
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(400, 400));
        panel.setBackground(new Color(0xD8F87A));
        panel.setBorder(new LineBorder(Color.BLACK,10));
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Musen!
        // Med ett MouseListener objekt får man alla metoder som kan behövas:
        panel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("x: " + e.getX());
                System.out.println("y: " + e.getY());

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("ENTER!!");


            }

            @Override
            public void mouseExited(MouseEvent e) {
                System.out.println("UT");
                panel.setBackground(Color.BLACK);

            }
        });
    }
}

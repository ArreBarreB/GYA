package prov.prov3;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class MyWindow {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setLayout(new FlowLayout());
        String[] pictures = {"boll.jpg","blomma.jpg","bil.jpg"};

        // 1 Visa ditt namn i fönstret. Papyrus, 50px och annan färg. X
        // 2 Lägg till en knapp med texten "Visa bild" X
        // 3 Ev en combobox med filnamn
        // 4 En JPanel med storlek 140x140 som visar en bild
        //   panel.setBorder(new LineBorder(Color.BLACK,10));

        JLabel label = new JLabel("Arvid");
        Font font = new Font("Papyrus",Font.BOLD,50);
        label.setFont(font);
        label.setForeground(Color.green);
        frame.add(label);


        Icon icon = new ImageIcon("bilder/blomma.jpg");
        JLabel label1 = new JLabel(icon);
        label1.setVisible(false);

        JButton knapp = new JButton("Visa bild.");
        knapp.addActionListener(e -> {
            label1.setVisible(true);

        });

        frame.add(knapp);
        frame.add(label1);

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(140,140));
        panel.setBorder(new LineBorder(Color.BLACK,10));
        //panel.set... ?? bild inuti :(
        frame.add(panel);




        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}

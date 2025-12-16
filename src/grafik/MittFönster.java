package grafik;

import javax.swing.*;
import java.awt.*;

public class MittFönster {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        FlowLayout flowLayout = new FlowLayout();
        frame.setLayout(flowLayout);
        frame.setSize(1000,700);
        Color co = new Color(255, 67, 0);
        frame.getContentPane().setBackground(co);

        JLabel label = new JLabel("Westgoat");
        Font font = new Font("Comic Sans",Font.ITALIC,200);
        label.setFont(font);
        Color c = new Color(14, 95, 232);
        label.setForeground(c);
        frame.add(label);


        JButton knapp = new JButton("Who?");
        knapp.addActionListener(e -> {
            System.out.println("Top 3 PG oat");
        });
        frame.add(knapp);

        JSlider slider = new JSlider(175,200,185);
        slider.setMajorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.addChangeListener(e -> {
            int size = slider.getValue();
            label.setFont(new Font(label.getFont().getName(), Font.PLAIN, size));
        });
        frame.add(slider);

        JSpinner spinner = new JSpinner();
        frame.add(spinner);

        Icon icon = new ImageIcon("bilder/westbrook.jpg");
        JLabel label1 = new JLabel(icon);
        frame.add(label1);

        




        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

package grafik;

import javax.swing.*;
import java.awt.*;

public class EnComboBox {
    private  String[] names = {"Turken", "Elot", "Isla", "Elvis Parlay", "Bob", "Arbid",
            "Jolle"};
    public static void main(String[] args) {
        new EnComboBox();
    }

    public EnComboBox () {
        JFrame frame = new JFrame();
        frame.setLayout(new FlowLayout());
        JLabel label = new JLabel("HEJ");
        label.setFont(new Font(null, Font.BOLD, 20));
        label.setForeground(new Color(0x880808));
        JComboBox<String> comboBox = new JComboBox<>(names);
        // Antag att jag vill ha endast namn i rullgardinen men sedan använda hela adressen
        // och kanske ännu mer saker.
        // Gör en liten klass!

        JButton button = new JButton("Visa addressen");

        PersonInfo p1 = new PersonInfo("Bosse", "Storgatan 23, 75000 Uppsala");
        PersonInfo p2 = new PersonInfo("Anna", "Dragarbrunnsgatan 1523, 101 11 Stockholm");
        PersonInfo []  personArray = {p1, p2};
        JComboBox<PersonInfo> comboBox2 = new JComboBox<>(personArray);

        button.addActionListener(e -> {
            // label.setText((String) comboBox.getSelectedItem());
            // OBS Typomvandling måste göras eftersom combobox har generella klassen Object
            // i rullgardinen
            PersonInfo p = (PersonInfo) comboBox2.getSelectedItem();
            label.setText(p.getAddress());
            frame.pack();
        });
        frame.add(comboBox2);

        frame.add(comboBox);
        frame.add(label);
        frame.add(button);

        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}

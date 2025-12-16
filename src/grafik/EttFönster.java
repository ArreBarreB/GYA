package grafik;

import javax.swing.*;
import java.awt.*;


public class EttFönster {
    public static void main(String[] args) {


        // Ett fönster med ditt namn
        // Det finns massor av klasser med komponenter till våra fönster
        // Dvs text, knappar, inmatningsrutor, checkboxes, radioknappar, bilder, mm!
        // Alla dessa har beskrivande namn
        // Med ett J först! De kommer från ett paket grafikkomponenter som heter swing.

        // Själva fönstret :
        JFrame frame = new JFrame();
        frame.setSize(750,400);
        // OBS just för en jframe måste man först hämta bakgrundspanelen
        // för att byta färg
        frame.getContentPane().setBackground(Color.MAGENTA);
        // Text placeras i ett fönster med hjälp av en så kallad "label"
        JLabel label = new JLabel("Elliot gillar snopp");
        frame.add(label);
        // Vi ändrar stil på texten med ett objekt av klassens font
        Font font = new Font("Times new roman", Font.BOLD, 65 );
        label.setFont(font);
        // Och textfärg:
        label.setForeground(Color.GREEN);
        frame.setLocation(300,300);
        frame.setTitle("Mitt balla fönster");
        frame.setVisible(true);
    }
}

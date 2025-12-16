package grafik;

import jdk.jfr.Frequency;

import javax.swing.*;
import java.awt.*;

public class EttFönsterNr2 {
    // Ett fönster med ditt namn!
    // Det finns massor av klasser
    // med komponenter till våra fönster
    // Dvs text, knappar, inmatningsrutor,
    // checkboxes, radioknappar, bilder, mm!
    // Alla dessa har beskrivande namn.
    // Med ett J först! De kommer från ett
    // paket med grafikkomponenter som heter swing.
    public static void main(String[] args) {

        // Själva fönstret:
        JFrame frame = new JFrame();
        // För att visa många komponenter har man två val:
        // 1 Själv bestämma storlek och position (krångligt)
        // 2 java får bestämma placering enligt programmerarens önskemål
        //   Då använder man en så kallad layout manager
        //   En enkel vanlig är FlowLayout, då hamnar alla på rad horisontellt
        FlowLayout flowLayout = new FlowLayout();
        frame.setLayout(flowLayout);

        frame.setSize(800,300);
        // OBS just för en jframe måste
        // man först hämta bakgrundspanelen ("innehållspanelen")
        // för att byta färg.
        frame.getContentPane().setBackground(Color.YELLOW);
        // Text placeras i ett fönster med hjälp av en så kallad
        // "label".
        JLabel label = new JLabel("Rosendal");
        // Vi ändrar stil på texten med ett objekt av klassen Font
        Font font = new Font("Times new roman",Font.BOLD,150);
        label.setFont(font);
        // Och textfärg:
        label.setForeground(Color.BLUE);
        frame.add(label);

        // Placering av fönster på skärmen (valfritt):
        frame.setLocation(300,300);

        // Vi lägger till en textruta där användaren kan skriva:
        JTextField textField = new JTextField();
        frame.add(textField);
        // Om vi vill ändra storlek: Önska storlek:
        textField.setPreferredSize(new Dimension(100,20));
        /*
         Vi vill hämta texten
         1 När man trycker retur
         2 En knapp i fönstret
         3 eller annat förstås
         vi gör 1 och 2
         I Java finns något som kallas "actionListener"
         När man gör något i programmet sker en "händelse"
         dvs en action. T.ex. klickar, rör musen, trycker på tangent osv.
         Då reagerar java på det och gör det som man har bestämt.
         I programmet lägger man till en lämplig "actionListener"
         som ser till att önskad sak händer.
         En actionListenr är egentligen ett objekt som har en viss förbestämd metod.
         (heter actionPerformed)
         Så:
         - en händelse
         - java kollar: finns något objekt som lyssnar på detta?
         - i så fall: kör metoden actionpeformed på objektet
         Förr: man skulle skapa klass och objekt osv..
         Nu: Java har förenklat detta
         Man skriver bara så här (och allt annat sker i bakgrunden)
         */
        textField.addActionListener(e -> {
            // Här skriver man koden som ska köras
            // Den reagerar på returknappen
            System.out.println("RETUR!!!");
            // Vi sätter textfieldets text i labeln:
            String text = textField.getText();
            label.setText(text);
        });
        // Vi lägger till en bild
        Icon icon = new ImageIcon("bilder/500x500.jpg");
        JLabel label1 = new JLabel(icon);
        frame.add(label1);

        // En knapp! Mycket vanligt!
        JButton button = new JButton("Fortsätt");
        button.addActionListener(e -> {
            // Detta körs när man klickar
            System.out.println("Du klickade!");
        });
        frame.add(button);



        // Om man vill ha text överst i fönstrets "ram"
        frame.setTitle("Mitt coola fönster");

        // Visa fönstret:
        frame.setVisible(true);
        // Om man vill att programmet ska avslutas när man klickar på krysset i hörnet:
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }


}

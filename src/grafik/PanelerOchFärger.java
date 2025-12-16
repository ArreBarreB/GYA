package grafik;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class PanelerOchFärger {
    public static void main(String[] args) {
        // För att placera några komponenter som hör ihop använder man ofta paneler
        // och sedan lägger man alla paneler i JFramen
        JFrame frame = new JFrame();
        /*
        Några bra layout managers:
        FlowLayout: alla på rad
        GridLayout: Rutmösnster
        BorderLayout: uppe, nere, vänster, höger, mitten
        BoxLayout : På rad (x eler y-led)
         */
        // Denna placerar komponenterna i rutmönster:
        // OBS alla rutor blir alltid lika stora

        // FÄRGER:
        // Varje färg består av rött grönt och blått
        // Java vill ha dessa som tal mellan 0-255
        // (eller annat godkänt format)
        Color color = new Color(42,42,42);


        // Miniuppgift
        // Ge de 4 olika rutorna olika färger utan if satser!


        frame.setLayout(new GridLayout(2,2));
        for (int i = 0; i < 4; i++) {
            JPanel panel = new JPanel();
            panel.setPreferredSize(new Dimension(200,200));
            Color c = new Color(i*50,255-80*i,100+10*i);
            panel.setBackground(c);

            panel.setBorder(new LineBorder(Color.black,1));
            JLabel label = new JLabel ("NR "+i);
            label.setForeground(Color.darkGray);
            panel.add(label);
            frame.add(panel);

        }
       // Intde denna längre:¨'
        // frame.setSize(300,300);

        // Istället:
        frame.pack();
        // Den kollar allt som finns och räknar ut optimal storlek.

        frame.setVisible(true);
    }
}

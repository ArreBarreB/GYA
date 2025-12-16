package flappy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyPlayField extends JPanel {
    private Timer timer;
    // x är fast
    private final int x = 100;
    // y kan variera, får börja på t.ex. 100:
    private int y = 100;
    private final double g = 450;
    private  double vy = 0;
    private final int deltaT = 40; // ms

    // Till hinder:
    private int xObsctacle;
    private boolean newObstacle = true;



    private Image bird;
    private int birdHeight;
    private int gap;
    private int yObstacle1,yObstacle2;

    private FlappyBirds flappyBirds;



    public FlappyPlayField(FlappyBirds f) {
        flappyBirds = f;
        bird = new ImageIcon("bilder/bird2.png").getImage();
        birdHeight = bird.getHeight(null);
        gap = birdHeight*2;

        int procOfScreen = 50;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        setBackground(new Color(139,212,245));
        int size = screenSize.height*procOfScreen/100;
        setPreferredSize(new Dimension(size,size));
        addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                System.out.println("TYPED");

            }

            @Override
            public void keyPressed(KeyEvent e) {
                System.out.println("PRESSED");
                vy=-300.0;
                repaint();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                System.out.println("RELEASED");
            }
        });
        setFocusable(true);
        timer = new Timer(deltaT, e->{
            // Längre upp har vi satt medelmsvariabeln: private int xObstacle;     private bolean newObstacle = true;

            if (newObstacle){
                System.out.println("Nytt hinder!");
                newObstacle = false;
                xObsctacle = getWidth();
            }
            xObsctacle -= 12;
            if (xObsctacle<0) newObstacle=true;

            vy+= g*deltaT/1000;
            int deltaY = (int)(vy*deltaT/1000);
            y+= deltaY;
            if (y>getHeight()-birdHeight || y<0 || (y<200 && Math.abs(x-xObsctacle)<5) ||
            (y+birdHeight>400 && Math.abs(x- xObsctacle)<5)){

                System.out.println("GAME OVER");
                timer.stop();
                flappyBirds.gameOver();
            }

            repaint();

        });

    }


    @Override
    protected void paintComponent(Graphics g) {
        // Deta körs automatiskt varje gång panelen ritas.
        /*
        Det sker när man:
        kör setVisibile
        kör rePaint
        drar i fönstret med musen för att ändra storlek
         */

        super.paintComponent(g);

        /*
        g.setColor(Color.BLACK);
        g.fillArc(x+35,y,40,40,150,60);
        g.setColor(Color.RED);
        g.fillOval(x,y,40,40);
        g.setColor(Color.BLACK);
        g.fillOval(x+25,y+10,9,8);
        g.setColor(Color.RED);
        int[] xCoordinates ={x+2, x+2, x-10, x-10, x+2};
        int[] yCoordinates ={y+10,y+30, y+10, y+30, y+10};
        g.fillPolygon(xCoordinates, yCoordinates, 5);
         */


        g.drawImage(bird,x,y, null);
        g.setColor(Color.green);
        g.fillRect(xObsctacle,0,50,125);
        g.setColor(Color.green);
        g.fillRect(xObsctacle,270,50,125);



    }

    public void start() {
        timer.start();


    }
}


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    private final int SCREEN_WIDTH = 600;
    private final int SCREEN_HEIGHT = 600;
    private final int UNIT_SIZE = 25;
    private final int ALL_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);

    private final int[] x = new int[ALL_UNITS];
    private final int[] y = new int[ALL_UNITS];

    private int bodyParts = 6;
    private int applesEaten;
    private int appleX, appleY;
    private char direction = 'R';
    private boolean running = false;
    private Timer timer;
    private String playerName;

    public GamePanel(String playerName) {
        this.playerName = playerName;
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true); // Wichtig für Tastatur-Events
        this.addKeyListener(new MyKeyAdapter()); // Fügt die Steuerung hinzu.
        startGame();
    }

    public void startGame() {
        newApple();
        running = true;
        timer = new Timer(150, this); // Das Spiel aktualisiert sich alle 150ms.
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {

            g.setColor(Color.red);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

            for (int i = 0; i < bodyParts; i++) {
                g.setColor(i == 0 ? Color.green : new Color(45, 180, 0));
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            }


            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Spieler: " + playerName, 10, 25);
            g.drawString("Score: " + applesEaten, 10, 50);

        } else {
            gameOver(g);
        }
    }

    public void newApple() {
        appleX = new Random().nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE;
        appleY = new Random().nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
    }

    public void move() {
        // Verschiebt den Körper der Schlange:
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }
        switch(direction) {
            case 'U': y[0] -= UNIT_SIZE; break;
            case 'D': y[0] += UNIT_SIZE; break;
            case 'L': x[0] -= UNIT_SIZE; break;
            case 'R': x[0] += UNIT_SIZE; break;
        }
    }

    public void checkApple() {
        if ((x[0] == appleX) && (y[0] == appleY)) {
            bodyParts++;
            applesEaten++;
            newApple();
        }
    }

    public void checkCollisions() {

        for (int i = bodyParts; i > 0; i--) {
            if ((x[0] == x[i]) && (y[0] == y[i])) running = false;
        }

        if (x[0] < 0 || x[0] >= SCREEN_WIDTH || y[0] < 0 || y[0] >= SCREEN_HEIGHT) running = false;

        if (!running) {
            timer.stop();
            new HighscoreManager().saveScore(playerName, applesEaten);
        }
    }

    public void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over, " + playerName, 150, 250);
        g.drawString("Score: " + applesEaten, 220, 300);
    }

    @Override
    // Diese Methode wird bei jedem Timer-Tick ausgeführt:
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkApple();
            checkCollisions();
        }
        repaint();
    }

    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch(e.getKeyCode()) {
                case KeyEvent.VK_LEFT: if(direction != 'R') direction = 'L'; break;
                case KeyEvent.VK_RIGHT: if(direction != 'L') direction = 'R'; break;
                case KeyEvent.VK_UP: if(direction != 'D') direction = 'U'; break;
                case KeyEvent.VK_DOWN: if(direction != 'U') direction = 'D'; break;
            }
        }
    }
}

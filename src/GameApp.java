
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameApp extends JFrame {

    public GameApp() {
        setTitle("Snike Game");
        setSize(820, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(new Painel());
        setResizable(false);
    }

    public static class Painel extends JPanel {

        int[] x = new int[100];
        int[] y = new int[100];
        int size = 3;
        int speed = 20;
        int fpsGame = 200;
        int score = 0;

        int eatX = 60;
        int eatY = 100;

        int dx = 1;
        int dy = 0;
        boolean changeDirection;

        Timer timer;

        Rectangle eat = new Rectangle(eatX, eatY, 20, 20);

        
        public Painel() {

            x[0] = 300;
            x[1] = 280;
            x[2] = 260;

            y[0] = 300;
            y[1] = 300;
            y[2] = 300;

            setFocusable(true);
            addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if(changeDirection == false) return;

                    switch(e.getKeyCode()) {
                        case KeyEvent.VK_W: {
                            if(dy != 1) {
                                dx = 0;
                                dy = -1;
                                changeDirection = false;
                            }
                            break;
                        }
                        case KeyEvent.VK_S: {
                            if(dy != -1) {
                                dx = 0;
                                dy = 1;
                                changeDirection = false;
                            }
                            break;
                        } 
                        case KeyEvent.VK_A: {
                            if(dx != 1) {
                                dx = -1;
                                dy = 0;
                                changeDirection = false;
                            }
                            break;
                        }
                        case KeyEvent.VK_D: {
                            if(dx != -1) {
                                dx = 1;
                                dy = 0;
                                changeDirection = false;
                            }
                            break;
                        }
                    }
                }
            });

            timer = new Timer(fpsGame, e -> {
                
                for(int i = size - 1; i > 0; i--) {
                    x[i] = x[i - 1];
                    y[i] = y[i - 1];
                }

                x[0] += dx * speed;
                y[0] += dy * speed;

                Rectangle head = new Rectangle(x[0], y[0], 20, 20);

                if(head.intersects(eat)) {
                    eat.x = (int)(Math.random() * 40) * 20;
                    eat.y = 100;

                    for(int i = 0; i < size; i++) {
                        if(eat.x == x[i]){
                            eat.x = (int)(Math.random() * 40) * 20;
                        }
                        if(eat.y == y[i]) {
                            eat.y = (int)(Math.random() * 40) * 20;
                        }
                    }

                    if(eat.y < 40) {eat.y = 40;} 
                    if(eat.y > 550) {eat.y = 540;}
                    if(eat.x > 770) {eat.x = 760;} 
                    if(eat.x < 20) {eat.x = 20;}

                    size += 1;
                    score += 20;
                    fpsGame -= 20;
                    if(fpsGame <= 60) {
                        fpsGame = 60;
                    }
                    timer.setDelay(fpsGame);
                }

                if(head.x < 20 || head.x > 770 || head.y < 40 || head.y == 560) {
                    timer.stop();
                }

                for(int i =1; i < size; i++) {
                    Rectangle bd = new Rectangle(x[i], y[i], 20, 20);

                    if(head.intersects(bd)) {
                        System.out.println("brake");
                        timer.stop();
                    }
                }

                changeDirection = true;

                repaint();
            });

            timer.start();
        }
        
        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            for(int i = 20; i < 780; i+=20) {
                for(int j = 40; j  < 560; j+=20) {
                    g.setColor(Color.BLACK);
                    g.drawRect(i, j, 20, 20);
                }
            }

            for(int i = 0; i < size; i++) {
                g.setColor(Color.RED);
                g.fillRect(x[i], y[i], 20, 20);
            }

            g.setColor(Color.BLUE);
            g.fillRect(eat.x, eat.y, eat.width, eat.height);

            g.setColor(Color.BLACK);
            g.fillRect(0, 0, 20, 600);
            g.fillRect(0, 0, 800, 40);
            g.fillRect(780, 0, 40, 600);
            g.fillRect(0, 560, 800, 40);

            g.setColor(Color.GRAY);
            g.fillRect(0, 0, 160, 40);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("SCORE: " + score, 20, 30);
        }
    }

    public static void main(String[] args){
        GameApp wc = new GameApp();
        wc.setVisible(true);
    }
}

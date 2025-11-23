import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameFrame1 extends JFrame implements ActionListener {
    int y3, x4, y4, z1, z2, z3;
    int x1 = 20, x2 = 60, y1 = 30, y2 = 200, x3, w = 0;
    Color c1 = Color.BLACK;
    Color c2;
    JPanel p1, p2, gamePanel;
    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10;
    JLabel titleLabel;

    public GameFrame1() {
        setLayout(new BorderLayout(10, 10)); // Add padding
        setTitle("Colorful Ball Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        getContentPane().setBackground(new Color(240, 248, 255)); // Light background

        // Title Label
        titleLabel = new JLabel("Interactive Ball Game", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        add(titleLabel, BorderLayout.NORTH);

        // Game Panel
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(new Color(255, 245, 230)); // Warm background for game area
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(x1, y1, c1, x1 + 30, y1 + 30, Color.WHITE);
                g2d.setPaint(gradient);
                g2d.fillOval(x1, y1, 30, 30);
                gradient = new GradientPaint(x2, y2, c1, x2 + 30, y2 + 30, Color.WHITE);
                g2d.setPaint(gradient);
                g2d.fillOval(x2, y2, 30, 30);
                z1 = c1.getRGB();
                if (z1 == z2) {
                    g2d.setColor(Color.GREEN);
                    g2d.drawString("WIN", 50, 40);
                }
            }
        };
        gamePanel.setPreferredSize(new Dimension(600, 300));
        add(gamePanel, BorderLayout.CENTER);

        // Initialize buttons with styling
        b1 = new JButton("Start"); b1.setBackground(Color.GREEN); b1.setForeground(Color.WHITE);
        b2 = new JButton("Stop"); b2.setBackground(Color.RED); b2.setForeground(Color.WHITE);
        b3 = new JButton("RED"); b3.setBackground(Color.RED); b3.setForeground(Color.WHITE);
        b4 = new JButton("GREEN"); b4.setBackground(Color.GREEN); b4.setForeground(Color.WHITE);
        b5 = new JButton("BLUE"); b5.setBackground(Color.BLUE); b5.setForeground(Color.WHITE);
        b6 = new JButton("PINK"); b6.setBackground(Color.PINK); b6.setForeground(Color.BLACK);
        b7 = new JButton("ORANGE"); b7.setBackground(Color.ORANGE); b7.setForeground(Color.BLACK);
        b8 = new JButton("YELLOW"); b8.setBackground(Color.YELLOW); b8.setForeground(Color.BLACK);
        b9 = new JButton("MAGENTA"); b9.setBackground(Color.MAGENTA); b9.setForeground(Color.WHITE);
        b10 = new JButton("BLACK"); b10.setBackground(Color.BLACK); b10.setForeground(Color.WHITE);

        // Add action listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);

        // Create panels and add buttons
        p1 = new JPanel();
        p2 = new JPanel(new GridLayout(2, 5, 5, 5)); // Grid layout for buttons
        p1.setBackground(new Color(240, 248, 255));
        p2.setBackground(new Color(240, 248, 255));
        
        p1.add(b1);
        p1.add(b2);
        
        p2.add(b3);
        p2.add(b4);
        p2.add(b5);
        p2.add(b6);
        p2.add(b7);
        p2.add(b8);
        p2.add(b9);
        p2.add(b10);

        add(p1, BorderLayout.WEST);
        add(p2, BorderLayout.SOUTH);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1) {
            w = 1;
            new Thread1(this).start();
            new Thread2(this).start();
            new Thread3(this).start();
            new Thread4(this).start();
            new Thread5(this).start();
            new Thread6(this).start();
            new Thread7(this).start();
            new Thread8(this).start();
            new Thread9(this).start();
        }
        
        if(e.getSource() == b2) {
            w = 0;
        }
        
        if(e.getSource() == b3) {
            c2 = Color.RED;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b4) {
            c2 = Color.GREEN;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b5) {
            c2 = Color.BLUE;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b6) {
            c2 = Color.PINK;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b7) {
            c2 = Color.ORANGE;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b8) {
            c2 = Color.YELLOW;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b9) {
            c2 = Color.MAGENTA;
            z2 = c2.getRGB();
        }
        
        if(e.getSource() == b10) {
            c2 = Color.BLACK;
            z2 = c2.getRGB();
        }
        
        gamePanel.repaint();
    }

    public static void main(String[] args) {
        new GameFrame1();
    }

    // Inner Thread classes
    class Thread1 extends Thread {
        GameFrame1 ball;
        
        Thread1(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            System.out.println("THREAD1");
            try {
                while(ball.w == 1) {
                    if(ball.x1 >= 495) ball.x1 = 0;
                    if(ball.x2 >= 495) ball.x2 = 20;
                    if(ball.y1 >= 390) ball.y1 = 30;
                    if(ball.y2 >= 395) ball.y2 = 0;
                    
                    ball.x1 = ball.x1 + 10;
                    ball.x2 = ball.x2 + 5;
                    ball.y1 = ball.y1 + 4;
                    ball.y2 = ball.y2 + 3;
                    
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread2 extends Thread {
        GameFrame1 ball;
        
        Thread2(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.RED;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread3 extends Thread {
        GameFrame1 ball;
        
        Thread3(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            System.out.println("THREAD3");
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.GREEN;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread4 extends Thread {
        GameFrame1 ball;
        
        Thread4(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            System.out.println("THREAD4");
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.BLUE;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread5 extends Thread {
        GameFrame1 ball;
        
        Thread5(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.PINK;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread6 extends Thread {
        GameFrame1 ball;
        
        Thread6(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.ORANGE;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread7 extends Thread {
        GameFrame1 ball;
        
        Thread7(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.YELLOW;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread8 extends Thread {
        GameFrame1 ball;
        
        Thread8(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.MAGENTA;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    class Thread9 extends Thread {
        GameFrame1 ball;
        
        Thread9(GameFrame1 ball) {
            this.ball = ball;
        }
        
        public void run() {
            try {
                while(ball.w == 1) {
                    ball.c1 = Color.BLACK;
                    ball.gamePanel.repaint();
                    Thread.sleep(100);
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
}
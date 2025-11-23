import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameFrame extends JFrame implements ActionListener {
    protected int y3, x4, y4, z1, z2, z3;
    protected int x1 = 20, x2 = 60, y1 = 30, y2 = 200, x3, w;
    protected Color c1, c2;
    private JPanel p1, p2;
    private JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10;
    protected GamePanel gamePanel;

    public GameFrame() {
        setTitle("Ball Game");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        gamePanel = new GamePanel();
        add(gamePanel, BorderLayout.CENTER);

        initializeButtons();
        setupPanels();
    }

    private void initializeButtons() {
        b1 = new JButton("Start");
        b2 = new JButton("Stop");
        b3 = new JButton("RED");
        b4 = new JButton("GREEN");
        b5 = new JButton("BLUE");
        b6 = new JButton("PINK");
        b7 = new JButton("ORANGE");
        b8 = new JButton("YELLOW");
        b9 = new JButton("MAGENTA");
        b10 = new JButton("BLACK");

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
    }

    private void setupPanels() {
        p1 = new JPanel();
        p2 = new JPanel();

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

        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.add(p1, BorderLayout.NORTH);
        controlPanel.add(p2, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }

    class GamePanel extends JPanel {
        public GamePanel() {
            c1 = new Color(z1, z2, z3);
            setPreferredSize(new Dimension(600, 400));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(c1);
            g.fillOval(x1, y1, 30, 30);
            g.fillOval(x2, y2, 30, 30);
            z1 = c1.getRGB();
            
            if(z1 == z2) {
                g.setColor(Color.BLACK);
                g.drawString("WIN", 50, 40);
            }
        }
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
        else if(e.getSource() == b2) {
            w = 0;
        }
        else if(e.getSource() == b3) {
            c2 = Color.RED;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b4) {
            c2 = Color.GREEN;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b5) {
            c2 = Color.BLUE;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b6) {
            c2 = Color.PINK;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b7) {
            c2 = Color.ORANGE;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b8) {
            c2 = Color.YELLOW;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b9) {
            c2 = Color.MAGENTA;
            z2 = c2.getRGB();
        }
        else if(e.getSource() == b10) {
            c2 = Color.BLACK;
            z2 = c2.getRGB();
        }
        gamePanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame();
            frame.setVisible(true);
        });
    }
}

// Thread Classes
class Thread1 extends Thread {
    protected GameFrame game;
    
    public Thread1(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                if(game.x1 >= 495) game.x1 = 0;
                if(game.x2 >= 495) game.x2 = 20;
                if(game.y1 >= 390) game.y1 = 30;
                if(game.y2 >= 395) game.y2 = 0;
                
                game.x1 += 10;
                game.x2 += 5;
                game.y1 += 4;
                game.y2 += 3;
                
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread2 extends Thread {
    protected GameFrame game;
    
    public Thread2(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.RED;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread3 extends Thread {
    protected GameFrame game;
    
    public Thread3(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.GREEN;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread4 extends Thread {
    protected GameFrame game;
    
    public Thread4(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.BLUE;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread5 extends Thread {
    protected GameFrame game;
    
    public Thread5(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.PINK;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread6 extends Thread {
    protected GameFrame game;
    
    public Thread6(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.ORANGE;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread7 extends Thread {
    protected GameFrame game;
    
    public Thread7(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.YELLOW;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread8 extends Thread {
    protected GameFrame game;
    
    public Thread8(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.MAGENTA;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread9 extends Thread {
    protected GameFrame game;
    
    public Thread9(GameFrame game) {
        this.game = game;
    }
    
    public void run() {
        try {
            while(game.w == 1) {
                game.c1 = Color.BLACK;
                game.gamePanel.repaint();
                Thread.sleep(100);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
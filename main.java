import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class Main extends JPanel {
    int playerX = 50;
    int playerY = 50;

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Render background
        setBackground(Color.DARK_GRAY);
        // Render player sprite / object
        g.setColor(Color.CYAN);
        g.fillRect(playerX, playerY, 40, 40);
        g.setColor(Color.WHITE);
        g.drawString("2D Game Engine - OOPS Architecture", 20, 30);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Interactive 2D Game Engine");
        Main gamePanel = new Main();
        
        frame.add(gamePanel);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

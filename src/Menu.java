
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Menu {
    Bakery game;
    Menu(Bakery game) {
        this.game = game;

    }
    void show()
    {
        game.getContentPane().removeAll();
        JPanel menuPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (game.bg != null) {
                    g.drawImage(game.bg, 0, 0, getWidth(), getHeight(), null);
                }
            }
        };
        menuPanel.setLayout(null);
        JPanel centerBox = new JPanel();
        centerBox.setLayout(null);
        centerBox.setBackground(new Color(255, 255, 255, 230));
        centerBox.setBounds(200, 100, 400, 350);
        centerBox.setBorder(BorderFactory.createLineBorder(new Color(255, 182, 193), 5, true));
        menuPanel.add(centerBox);
        JLabel title = new JLabel("Моя кондитерская", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setBounds(0, 30, 400, 50);
        centerBox.add(title);
        JButton startBtn = new JButton("начать игру");
        startBtn.setFont(new Font("Serif", Font.ITALIC, 28));
        startBtn.setBounds(100, 120, 200, 50);
        startBtn.setContentAreaFilled(false);
        startBtn.setBorderPainted(false);
        startBtn.setFocusPainted(false);
        centerBox.add(startBtn);
        JButton rulesBtn = new JButton("правила игры");
        rulesBtn.setFont(new Font("Serif", Font.ITALIC, 28));
        rulesBtn.setBounds(100, 200, 200, 50);
        rulesBtn.setContentAreaFilled(false);
        rulesBtn.setBorderPainted(false);
        rulesBtn.setFocusPainted(false);
        centerBox.add(rulesBtn);
        startBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.getContentPane().removeAll();
                game.showDayScreen();
            }
        });
        rulesBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.getContentPane().removeAll();
                game.showRules();

            }

        });
        game.add(menuPanel);
        game.revalidate();
        game.repaint();

    }

}
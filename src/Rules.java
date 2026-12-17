
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Rules {
    Bakery game;
    Rules(Bakery game) {
        this.game = game;

    }
    void show()

    {
        JPanel rulesPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (game.bg != null) {
                    g.drawImage(game.bg, 0, 0, getWidth(), getHeight(), null);

                }
                if (game.scroll != null) {
                    g.drawImage(game.scroll, 100, 50, 600, 500, null);

                }

            }

        };
        rulesPanel.setLayout(null);
        JButton backBtn = new JButton("Вернуться в меню");
        backBtn.setBounds(300, 480, 200, 40);
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.getContentPane().removeAll();
                game.showMenu();

            }

        });
        rulesPanel.add(backBtn);
        game.add(rulesPanel);
        game.revalidate();
        game.repaint();

    }

}



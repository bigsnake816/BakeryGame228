
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
public class Day {
    Bakery game;
    Day(Bakery game) {
        this.game = game;

    }
    void show()
    {
        JPanel dayPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (game.bg != null) {
                    g.drawImage(game.bg, 0, 0, getWidth(), getHeight(), null);

                }

            }

        };
        dayPanel.setLayout(null);
        JLabel dayLabel = new JLabel("День 1", SwingConstants.CENTER);
        dayLabel.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 120));
        dayLabel.setBounds(0, 200, 800, 150);
        dayPanel.add(dayLabel);
        JLabel hint = new JLabel("Нажмите в любом месте, чтобы продолжить", SwingConstants.CENTER);
        hint.setFont(new Font("Arial", Font.PLAIN, 14));
        hint.setBounds(0, 500, 800, 30);
        dayPanel.add(hint);
        dayPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                game.getContentPane().removeAll();
                game.showCustomerOrder();
            }
        });
        game.add(dayPanel);
        game.revalidate();
        game.repaint();
    }
}




import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Kitchen {
    Bakery game;
    Kitchen(Bakery game) {
        this.game = game;

    }
    void show()
    {
        JPanel kitchenPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (game.kitchen_bg != null) {
                    g.drawImage(game.kitchen_bg, 0, 0, getWidth(), getHeight(), null);
                }
            }
        };
        JButton btnLockedStrawberry = new JButton();
        btnLockedStrawberry.setBounds(730, 140, 110, 110);
        btnLockedStrawberry.setContentAreaFilled(false);
        btnLockedStrawberry.setBorderPainted(false);
        btnLockedStrawberry.setFocusPainted(false);
        btnLockedStrawberry.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Этот ингредиент еще недоступен!");
            }
        });
        kitchenPanel.add(btnLockedStrawberry);
        JButton btnLockedCherry = new JButton();
        btnLockedCherry.setBounds(850, 140, 110, 110);
        btnLockedCherry.setContentAreaFilled(false);
        btnLockedCherry.setBorderPainted(false);
        btnLockedCherry.setFocusPainted(false);
        btnLockedCherry.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Этот ингредиент еще недоступен!");
            }
        });
        kitchenPanel.add(btnLockedCherry);
        JButton btnLockedGlaze = new JButton();
        btnLockedGlaze.setBounds(970, 140, 110, 110);
        btnLockedGlaze.setContentAreaFilled(false);
        btnLockedGlaze.setBorderPainted(false);
        btnLockedGlaze.setFocusPainted(false);
        btnLockedGlaze.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Этот ингредиент еще недоступен!");
            }
        });
        kitchenPanel.add(btnLockedGlaze);
        kitchenPanel.setLayout(null);
        JLabel moneyLabel = new JLabel("Монеты: " + game.money);
        moneyLabel.setFont(new Font("Arial", Font.BOLD, 20));
        moneyLabel.setBounds(50, 20, 150, 30);
        kitchenPanel.add(moneyLabel);
        JLabel dayLabel = new JLabel("День " + game.currentDay);
        dayLabel.setFont(new Font("Arial", Font.BOLD, 20));
        dayLabel.setBounds(200, 20, 150, 30);
        kitchenPanel.add(dayLabel);
        JLabel orderLabel = new JLabel("<html><div style='text-align: center;'>" + game.currentOrderString + "</div></html>");
        orderLabel.setFont(new Font("Arial", Font.BOLD, 16));
        orderLabel.setBounds(1228, 20, 280, 70);
        orderLabel.setOpaque(true);
        orderLabel.setBackground(Color.WHITE);
        orderLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        orderLabel.setHorizontalAlignment(SwingConstants.CENTER);
        kitchenPanel.add(orderLabel);
        game.add(kitchenPanel);
        game.revalidate();
        game.repaint();
    }
}



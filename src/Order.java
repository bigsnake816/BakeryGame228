
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
public class Order {
    Bakery game;
    Order(Bakery game) {
        this.game = game;

    }
    void show()
    {
        JPanel orderPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (game.bg != null) {
                    g.drawImage(game.bg, 0, 0, getWidth(), getHeight(), null);
                }

            }

        };
        orderPanel.setLayout(null);
        Random random = new Random();
        int choice = random.nextInt(3);
        if (choice == 0) {
            game.currentCustomer = game.customer1;
        } else if (choice == 1) {
            game.currentCustomer = game.customer2;
        } else {
            game.currentCustomer = game.customer3;

        }
        if (game.currentCustomer != null) {
            Image scaledCustomer = game.currentCustomer.getScaledInstance(220, 300, Image.SCALE_SMOOTH);
            JLabel customerLabel = new JLabel(new ImageIcon(scaledCustomer));
            customerLabel.setBounds(200, 150, 220, 330);
            orderPanel.add(customerLabel);
        }
        JPanel bubblePanel = new JPanel();
        bubblePanel.setBackground(Color.WHITE);
        bubblePanel.setBounds(400, 150, 350, 100);
        bubblePanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2, true));
        bubblePanel.setLayout(new BorderLayout());
        String[] cakes = {"шоколадный", "ванильный"};
        String[] creams = {"шоколадным", "ванильным"};
        String randCake = cakes[random.nextInt(cakes.length)];
        String randCream = creams[random.nextInt(creams.length)];
        String sprinkleText = "";
        int wantSprinkles = random.nextInt(2);
        if (wantSprinkles == 1) {
            sprinkleText = " и посыпкой";
        }
        game.currentOrderString = "Мне нужен " + randCake + " торт<br>с " + randCream + " кремом" + sprinkleText + ".";
        JLabel orderText = new JLabel("<html><div style='text-align: center;'>" + game.currentOrderString + "</div></html>", SwingConstants.CENTER);
        orderText.setFont(new Font("Arial", Font.BOLD, 18));
        bubblePanel.add(orderText, BorderLayout.CENTER);
        orderPanel.add(bubblePanel);
        JButton acceptBtn = new JButton("Принять заказ");
        acceptBtn.setFont(new Font("Arial", Font.BOLD, 18));
        acceptBtn.setBounds(450, 450, 200, 50);
        acceptBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.getContentPane().removeAll();
                game.showKitchen();
            }
        });
        orderPanel.add(acceptBtn);
        game.add(orderPanel);
        game.revalidate();
        game.repaint();
    }
}



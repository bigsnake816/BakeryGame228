import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
public class Bakery extends JFrame
{
    public BufferedImage bg, scroll, kitchen_bg;
    public BufferedImage customer1, customer2, customer3, currentCustomer;
    int money=0;
 int currentDay = 1;
 String currentOrderString = " ";
 Bakery()
 {
 setTitle("Моя кондитерская");
 setSize(800, 600);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 try {
 bg = ImageIO.read(new File("src/img/bg.png"));
 scroll = ImageIO.read(new File("src/img/scroll.png"));
 customer1 = ImageIO.read(new File("src/img/customer1.png"));
 customer2 = ImageIO.read(new File("src/img/customer2.png"));
 customer3 = ImageIO.read(new File("src/img/customer3.png"));
 kitchen_bg = ImageIO.read(new File("src/img/kitchen_bg.png"));
 } catch (Exception e) {
throw new RuntimeException(e);
 }
 showMenu();
}
void showMenu()
{
    new Menu(this).show();
}
 void showRules() { new Rules(this).show(); }
 void showDayScreen()  { new Day(this).show(); }
 void showCustomerOrder()
 {
     new Order(this).show();
 }
 void showKitchen()  {
     new Kitchen(this).show();
 }
public static void main(String[] args) {
     Bakery game = new Bakery();
 game.setVisible(true);
}
}


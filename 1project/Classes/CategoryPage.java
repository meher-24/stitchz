import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CategoryPage extends JFrame implements ActionListener {
    String category;
    JButton item1, item2, item3, item4;
    JButton backBtn, proceedBtn;
    JLabel totalLabel;
    ArrayList<Integer> cartPrices = new ArrayList<>();
    int total = 0;

    public CategoryPage(String cat){
        super(cat + " Items");
        category = cat;
        this.setSize(800,450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel bgPanel = new BackgroundPanel("images/bg.jpg");
        bgPanel.setLayout(null);
        this.setContentPane(bgPanel);

        String[] images = new String[4];
        int price = 0;

        switch(cat){
            case "Tshirt": images=new String[]{"images/t1.jpg","images/t2.jpg","images/t3.jpg","images/t4.jpg"}; price=499; break;
            case "Shirt": images=new String[]{"images/s1.jpg","images/s2.jpg","images/s3.jpg","images/s4.jpg"}; price=799; break;
            case "Shoes": images=new String[]{"images/sh1.jpg","images/sh2.jpg","images/sh3.jpg","images/sh4.jpg"}; price=1499; break;
            case "Trousers": images=new String[]{"images/tr1.jpg","images/tr2.jpg","images/tr3.jpg","images/tr4.jpg"}; price=999; break;
        }

        totalLabel = new JLabel("Total: 0 TK");
        totalLabel.setBounds(300, 20, 250, 30);
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 22));
        totalLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(totalLabel);

        int startX = 250;
        int startYTop = 100;
        int startYBottom = 250;
        int spacing = 160;

        item1 = createItemButton(images[0],startX,startYTop,120,120,price,bgPanel);
        item2 = createItemButton(images[1],startX+spacing,startYTop,120,120,price,bgPanel);
        item3 = createItemButton(images[2],startX,startYBottom,120,120,price,bgPanel);
        item4 = createItemButton(images[3],startX+spacing,startYBottom,120,120,price,bgPanel);

        backBtn = new JButton("Back");
        backBtn.setBounds(50, 370, 120, 30);
        backBtn.addActionListener(this);
        bgPanel.add(backBtn);

        proceedBtn = new JButton("Proceed");
        proceedBtn.setBounds(630, 370, 120, 30);
        proceedBtn.addActionListener(this);
        bgPanel.add(proceedBtn);
    }

    private JButton createItemButton(String path,int x,int y,int w,int h,int price,JPanel bgPanel){
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(w,h,Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(img));
        imgLabel.setBounds(x,y,w,h);
        bgPanel.add(imgLabel);

        JLabel priceLabel = new JLabel("Price: " + price + " TK");
        priceLabel.setBounds(x, y+h+5, w, 20);
        priceLabel.setForeground(Color.WHITE);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(priceLabel);

        JButton btn = new JButton();
        btn.setBounds(x, y, w, h);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setActionCommand(String.valueOf(price));
        btn.addActionListener(this);
        bgPanel.add(btn);
        return btn;
    }

    public void actionPerformed(ActionEvent ae){
        Object src = ae.getSource();
        if(src==backBtn){
            Homepage home = new Homepage();
            home.setVisible(true);
            this.setVisible(false);
        } else if(src==proceedBtn){
            Payment pay = new Payment(cartPrices);
            pay.setVisible(true);
            this.setVisible(false);
        } else {
            JButton btn = (JButton) src;
            int price = Integer.parseInt(btn.getActionCommand());
            cartPrices.add(price);
            total += price;
            totalLabel.setText("Total: " + total + " TK");
        }
    }
}


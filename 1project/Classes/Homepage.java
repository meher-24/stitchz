import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Homepage extends JFrame implements ActionListener {
    JButton tshirtBtn, shirtBtn, shoesBtn, trouserBtn, backBtn;

    public Homepage() {
        super("STITCHZ Homepage");
        this.setSize(800,450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel bgPanel = new BackgroundPanel("images/bg.jpg");
        bgPanel.setLayout(null);
        this.setContentPane(bgPanel);

        tshirtBtn = createButton("images/tshirt.jpg",100,50,150,150); bgPanel.add(tshirtBtn);
        shirtBtn = createButton("images/shirt.jpg",300,50,150,150); bgPanel.add(shirtBtn);
        shoesBtn = createButton("images/shoes.jpg",100,250,150,150); bgPanel.add(shoesBtn);
        trouserBtn = createButton("images/trouser.jpg",300,250,150,150); bgPanel.add(trouserBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(650,350,100,30);
        backBtn.addActionListener(this);
        bgPanel.add(backBtn);
    }

    private JButton createButton(String path,int x,int y,int w,int h){
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(w,h,Image.SCALE_SMOOTH);
        JButton btn = new JButton(new ImageIcon(img));
        btn.setBounds(x,y,w,h);
        btn.addActionListener(this);
        return btn;
    }

    public void actionPerformed(ActionEvent ae){
        Object src = ae.getSource();
        if(src==tshirtBtn) new CategoryPage("Tshirt").setVisible(true);
        else if(src==shirtBtn) new CategoryPage("Shirt").setVisible(true);
        else if(src==shoesBtn) new CategoryPage("Shoes").setVisible(true);
        else if(src==trouserBtn) new CategoryPage("Trousers").setVisible(true);
        else if(src==backBtn) {
            Login login = new Login();
            login.setVisible(true);
            this.setVisible(false);
        }
        this.setVisible(false);
    }
}

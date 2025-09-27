import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Payment extends JFrame implements ActionListener {
    JRadioButton cod, mobile;
    JRadioButton bkash, nagad;
    JTextField mobileTF, addressTF;
    JLabel inputLabel, totalLabel;
    JButton payBtn, backBtn;
    ArrayList<Integer> cartPrices;
    int total = 0;

    public Payment(ArrayList<Integer> c){
        super("Payment");
        cartPrices = c;
        for(int p : cartPrices) total += p;

        this.setSize(800,450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel bgPanel = new BackgroundPanel("images/bg.jpg");
        bgPanel.setLayout(null);
        this.setContentPane(bgPanel);

        totalLabel = new JLabel("Amount to Pay: " + total + " TK");
        totalLabel.setBounds(50,20,300,30);
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 22));
        bgPanel.add(totalLabel);

        cod = new JRadioButton("Cash on Delivery");
        cod.setBounds(50,70,200,30);
        cod.setForeground(Color.BLACK);
        cod.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(cod);

        mobile = new JRadioButton("Mobile Banking");
        mobile.setBounds(50,120,200,30);
        mobile.setForeground(Color.BLACK);
        mobile.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(mobile);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(cod);
        bg1.add(mobile);

        bkash = new JRadioButton("Bkash");
        bkash.setBounds(300,120,100,30);
        bkash.setForeground(Color.BLACK);
        bkash.setFont(new Font("Arial", Font.BOLD, 16));
        bkash.setVisible(false);
        bgPanel.add(bkash);

        nagad = new JRadioButton("Nagad");
        nagad.setBounds(420,120,100,30);
        nagad.setForeground(Color.BLACK);
        nagad.setFont(new Font("Arial", Font.BOLD, 16));
        nagad.setVisible(false);
        bgPanel.add(nagad);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(bkash);
        bg2.add(nagad);

        inputLabel = new JLabel("");
        inputLabel.setBounds(50,160,250,30);
        inputLabel.setForeground(Color.WHITE);
        inputLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(inputLabel);

        addressTF = new JTextField();
        addressTF.setBounds(50,190,300,30);
        addressTF.setVisible(false);
        bgPanel.add(addressTF);

        mobileTF = new JTextField();
        mobileTF.setBounds(50,190,300,30);
        mobileTF.setVisible(false);
        bgPanel.add(mobileTF);

        payBtn = new JButton("Pay");
        payBtn.setBounds(600,350,100,30);
        payBtn.addActionListener(this);
        bgPanel.add(payBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(50,350,100,30);
        backBtn.addActionListener(this);
        bgPanel.add(backBtn);

        cod.addActionListener(e->{
            addressTF.setVisible(true);
            inputLabel.setText("Enter Address:");
            mobileTF.setVisible(false);
            bkash.setVisible(false);
            nagad.setVisible(false);
        });

        mobile.addActionListener(e->{
            addressTF.setVisible(false);
            mobileTF.setVisible(true);
            inputLabel.setText("Enter Mobile Number:");
            bkash.setVisible(true);
            nagad.setVisible(true);
        });
    }

    public void actionPerformed(ActionEvent ae){
        String cmd = ae.getActionCommand();

        if(cmd.equals("Pay")){
            if(cod.isSelected()){
                if(addressTF.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this,"Enter Address!");
                    return;
                }
            } else if(mobile.isSelected()){
                if(!bkash.isSelected() && !nagad.isSelected()){
                    JOptionPane.showMessageDialog(this,"Select Bkash or Nagad!");
                    return;
                }
                if(mobileTF.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this,"Enter Mobile Number!");
                    return;
                }
            } else{
                JOptionPane.showMessageDialog(this,"Select Payment Method!");
                return;
            }

            JOptionPane.showMessageDialog(this,"Thank you for being a part of STITCHZ");
            System.exit(0);

        } else if(cmd.equals("Back")){
            Homepage home = new Homepage();
            home.setVisible(true);
            this.setVisible(false);
        }
    }
}


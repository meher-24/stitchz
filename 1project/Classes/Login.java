import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class Login extends JFrame implements ActionListener {
    JLabel nameLabel, emailLabel, passLabel;
    JTextField nameTF, emailTF;
    JPasswordField passPF;
    JButton loginBtn, registerBtn, exitBtn;
    BackgroundPanel bgPanel;
	File userFile = new File("users.txt");

    public Login() {
        super("STITCHZ");
        this.setSize(800, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        bgPanel = new BackgroundPanel("images/reg_bg.jpg");
        bgPanel.setLayout(null);
        this.setContentPane(bgPanel);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(200,100,100,30);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(nameLabel);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(200,150,100,30);
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(emailLabel);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(200,200,100,30);
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bgPanel.add(passLabel);

        nameTF = new JTextField();
        nameTF.setBounds(300,100,150,30);
        bgPanel.add(nameTF);

        emailTF = new JTextField();
        emailTF.setBounds(300,150,150,30);
        bgPanel.add(emailTF);

        passPF = new JPasswordField();
        passPF.setBounds(300,200,150,30);
        bgPanel.add(passPF);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(150, 280, 100, 30);
        registerBtn.addActionListener(this);
        bgPanel.add(registerBtn);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(325, 280, 100, 30);
        loginBtn.addActionListener(this);
        bgPanel.add(loginBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(500, 280, 100, 30);
        exitBtn.addActionListener(this);
        bgPanel.add(exitBtn);
    }

    public void actionPerformed(ActionEvent ae){
        String command = ae.getActionCommand();

        if(command.equals("Register")){
            String name = nameTF.getText();
            String email = emailTF.getText();
            String pass = new String(passPF.getPassword());

            if(name.isEmpty() || email.isEmpty() || pass.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields!");
            } else {
                JOptionPane.showMessageDialog(this,"Now click Login to enjoy shopping with STITCHZ");
            }
        }
        else if(command.equals("Login")){
            Homepage home = new Homepage();
            home.setVisible(true);
            this.setVisible(false);
        }
        else if(command.equals("Exit")){
            System.exit(0);
        }
    }
}

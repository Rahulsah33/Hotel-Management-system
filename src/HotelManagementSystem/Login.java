package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JPasswordField passwordField;
    JTextField  userNameText;

    JButton login, cancel;

    Login() {
        super("Login");


        JLabel user = new JLabel("UserName");
        user.setBounds(40,40,100,20);
        add(user);


        userNameText =  new JTextField();
        userNameText.setBounds(140,40,150,20);
        add(userNameText);

        JLabel password = new JLabel("Password");
        password.setBounds(40, 90,100,20);
        add(password);

        passwordField = new JPasswordField();
        passwordField.setBounds(140,90,150,20);
        add(passwordField);


        login = new JButton("Login");
        login.setBounds(60, 150, 100,30);
        login.setForeground(Color.black);
        login.addActionListener(this);
        add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(180,150,100,30);
        cancel.setForeground(Color.black);
        cancel.addActionListener(this);
        add(cancel);


         ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Icons/second.jpg"));
         Image i2 = img.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
         ImageIcon  i3 = new ImageIcon(i2);
         JLabel image = new JLabel(i3);
         image.setBounds(350,15,200,200);
         add(image);




        setLayout(null);
        getContentPane().setBackground(Color.white);
        setBounds(500, 200,600,300);




        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==login) {
            String user = userNameText.getText();
            String password = passwordField.getText();


            try {

                DBConnection c = new DBConnection();

                String query = "select * from login where username =  '"+user+"' and password = '"+password+"'";

                ResultSet resultSet = c.statement.executeQuery(query);

                if (resultSet.next()){
                    setVisible(false);
                    new DashBoard();

                }else {
                    JOptionPane.showMessageDialog(null, "Invalid UserName or Password");
                    setVisible(false);
                }


            }catch (Exception E ) {
                E.printStackTrace();
            }


        } else if (e.getSource()==cancel) {
            setVisible(false);
            new Hotel_Management_System();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Hotel_Management_System extends JFrame implements ActionListener {

    JButton next;
    JMenuItem aboutUs, contactUs, ourService, ourPrides, exit;

    Hotel_Management_System() {
        super("Hotel Management System");

        // Frame settings
        setSize(1336, 565);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background image
        ImageIcon Img = new ImageIcon(ClassLoader.getSystemResource("RR/abc.jpg"));
        Image i2 = Img.getImage().getScaledInstance(1300, 500, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 1336, 565);
        add(background);

        // Logo
        ImageIcon logo = new ImageIcon(ClassLoader.getSystemResource("RR/logo.jpg"));
        Image logo2 = logo.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logo2));
        logoLabel.setBounds(18, 0, 150, 150);
        background.add(logoLabel);

        // Welcome text
        JLabel welcomeText = new JLabel("WELCOME TO HOTEL RR");
        welcomeText.setBounds(500, 20, 1000, 90);
        welcomeText.setForeground(new Color(111, 155, 171));
        welcomeText.setFont(new Font("Serif", Font.BOLD, 35));
        background.add(welcomeText);

        // Blinking text using Timer (non-blocking)
        Timer blinkTimer = new Timer(800, new ActionListener() {
            private boolean visible = true;

            @Override
            public void actionPerformed(ActionEvent e) {
                welcomeText.setVisible(visible);
                visible = !visible;
            }
        });
        blinkTimer.start();

        // Next button
        next = new JButton("Next");
        next.setBounds(1150, 400, 100, 30);
        next.setFont(new Font("Serif", Font.BOLD, 20));
        next.setBackground(new Color(173, 216, 230));
        next.setForeground(Color.BLACK);
        next.addActionListener(this);
        background.add(next);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(Box.createHorizontalGlue()); // push items to right

        JMenu menu = new JMenu("Hotel Profile");
        menu.setFont(new Font("Serif", Font.PLAIN, 20));

        // MenuItems
        aboutUs = new JMenuItem("About Us");
        contactUs = new JMenuItem("Contact Us");
        ourService = new JMenuItem("Our Services");
        ourPrides = new JMenuItem("Our Prides");
        exit = new JMenuItem("Exit");

        JMenuItem[] items = {aboutUs, contactUs, ourService, ourPrides, exit};
        for (JMenuItem item : items) {
            item.setFont(new Font("Monospaced", Font.PLAIN, 15));
            item.addActionListener(this);
            menu.add(item);
        }

        menuBar.add(menu);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        try {
            if (src == next) {
                dispose();
                new Login();
            } else if (src == aboutUs) {
                dispose();
                new AboutUs();
            } else if (src == contactUs) {
                dispose();
                new ContactUs();
            } else if (src == ourService) {
                dispose();
                new OurServices();
            } else if (src == ourPrides) {
                dispose();
                new OurPrides();
            } else if (src == exit) {
                System.exit(0);
            }


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Hotel_Management_System());
    }
}

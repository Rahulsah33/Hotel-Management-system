package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AboutUs extends JFrame implements ActionListener {

    JButton back;

    AboutUs() {
        setTitle("About Us");
        getContentPane().setBackground(new Color(15, 130, 140));
        setLayout(null);

        // Heading
        JLabel heading = new JLabel("About Us");
        heading.setFont(new Font("Tahoma", Font.BOLD, 40));
        heading.setForeground(Color.WHITE);
        heading.setBounds(100, 20, 300, 50);
        add(heading);

        // About text
        JTextArea aboutText = new JTextArea(
                "Welcome to Hotel RR!\n\n" +
                        "We are committed to offering our guests an exceptional stay, blending " +
                        "luxury with comfort. Our hotel provides world-class amenities, fine dining, " +
                        "and top-notch hospitality services.\n\n" +
                        "Whether you're traveling for business or leisure, Hotel RR is your perfect choice."
        );
        aboutText.setFont(new Font("Serif", Font.PLAIN, 16));
        aboutText.setBackground(new Color(60, 129, 183));
        aboutText.setForeground(Color.BLACK);
        aboutText.setEditable(false);
        aboutText.setLineWrap(true);
        aboutText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(aboutText);
        scrollPane.setBounds(30, 100, 400, 250);
        add(scrollPane);

        // Hotel image
        ImageIcon Img = new ImageIcon(ClassLoader.getSystemResource("RR/about.jpg"));
        Image i2 = Img.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(460, 100, 400, 400);
        add(image);

        // Back button
        back = new JButton("← Back");
        back.setFont(new Font("Tahoma", Font.PLAIN, 16));
        back.setBounds(200, 400, 100, 30);
        back.setBackground(Color.WHITE);
        back.setForeground(new Color(15, 130, 140));
        back.addActionListener(this);
        add(back);

        // Frame settings
        setSize(900, 550);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            dispose();
            SwingUtilities.invokeLater(() -> new Hotel_Management_System());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AboutUs());
    }
}

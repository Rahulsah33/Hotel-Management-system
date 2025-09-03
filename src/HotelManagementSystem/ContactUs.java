package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ContactUs extends JFrame implements ActionListener {

    JButton backBtn;

    ContactUs() {
        setTitle("Contact Us");
        getContentPane().setBackground(new Color(15, 130, 140));
        setLayout(null);

        // Heading
        JLabel heading = new JLabel("Contact Us");
        heading.setBounds(340, 30, 300, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 35));
        heading.setForeground(Color.WHITE);
        add(heading);

        // Card panel
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        card.setLayout(null);
        card.setBackground(new Color(0, 180, 200));
        card.setBounds(250, 100, 400, 250);
        add(card);

        // Email label
        JLabel emailLabel = new JLabel("✉ Email Me : rr@hotel.com");
        emailLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setBounds(30, 30, 340, 30);
        card.add(emailLabel);

        // Address label
        JLabel addressLabel = new JLabel(
                "<html>🏨 Address:<br>" +
                        "Hotel RR,<br>" +
                        "Near City Center Mall,<br>" +
                        "Bangalore, Karnataka, India</html>"
        );
        addressLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        addressLabel.setForeground(Color.WHITE);
        addressLabel.setBounds(30, 70, 340, 120);
        card.add(addressLabel);

        // Back button
        backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
        backBtn.setBounds(400, 450, 100, 30);
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(15, 130, 140));
        backBtn.addActionListener(this);
        add(backBtn);

        // Frame settings
        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            dispose();
            SwingUtilities.invokeLater(() -> new Hotel_Management_System());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ContactUs());
    }
}

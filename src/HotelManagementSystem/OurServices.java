package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OurServices extends JFrame implements ActionListener {

    JButton back;

    OurServices() {
        super("Our Services");

        // Frame settings
        setSize(900, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(132, 146, 147));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        JLabel heading = new JLabel("Our Services");
        heading.setFont(new Font("Tahoma", Font.BOLD, 40));
        heading.setForeground(Color.WHITE);
        heading.setBounds(220, 20, 400, 50);
        add(heading);

        // Card panel for services
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS)); // vertical layout
        card.setBackground(new Color(157, 148, 147));
        card.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));

          // Add services as JLabels
        String[] services = {
                "• 24/7 Room Service",
                "• Free Wi-Fi",
                "• Swimming Pool",
                "• Spa and Wellness Center",
                "• Fine Dining Restaurant",
                "• Conference & Meeting Rooms",
                "• Airport Pickup & Drop",
                "• Gym and Fitness Center",
                "• Laundry Service",
                "• Bar & Lounge",
                "• Kids Play Area"
        };

        for (String service : services) {
            JLabel serviceLabel = new JLabel(service);
            serviceLabel.setFont(new Font("Serif", Font.PLAIN, 20));
            serviceLabel.setForeground(Color.WHITE);
            serviceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(serviceLabel);
            card.add(Box.createRigidArea(new Dimension(0, 10))); // spacing
        }

         // Wrap the card panel in a scroll pane
        JScrollPane scrollPane = new JScrollPane(card);
        scrollPane.setBounds(50, 100, 400, 350); // position and size
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane);

        // Services image
        ImageIcon Img = new ImageIcon(ClassLoader.getSystemResource("RR/service.jpg"));
        Image i2 = Img.getImage().getScaledInstance(350, 400, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(460, 100, 400, 400);
        add(image);


        // Back button
        back = new JButton("← Back");
        back.setFont(new Font("Tahoma", Font.PLAIN, 16));
        back.setBounds(200, 500, 100, 30);
        back.setBackground(Color.WHITE);
        back.setForeground(new Color(15, 130, 140));
        back.addActionListener(this);
        add(back);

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
        SwingUtilities.invokeLater(() -> new OurServices());
    }
}

package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OurPrides extends JFrame implements ActionListener {

    JButton backBtn;

    OurPrides() {


        super("Our Prides");
        getContentPane().setBackground(new Color(15, 130, 140));
        setLayout(null);


        // Heading
        JLabel heading = new JLabel("Our Prides");
        heading.setFont(new Font("Tahoma", Font.BOLD, 40));
        heading.setForeground(Color.WHITE);
        heading.setBounds(650, 50, 400, 40);
        add(heading);





        // ---------------- CEO Section ----------------
        ImageIcon ceoImg = new ImageIcon(ClassLoader.getSystemResource("RR/rahul.jpg"));
        Image ceoResized = ceoImg.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
        JLabel ceoImage = new JLabel(new ImageIcon(ceoResized));
        ceoImage.setBounds(20, 100, 150, 200);
        add(ceoImage);

        JPanel ceoCard = createRoundedPanel();
        ceoCard.setBounds(150, 100, 400, 200);
        add(ceoCard);

        JLabel ceoLabel = new JLabel(
                "<html><div style='text-align: center;'>" +
                        "<h2 style='color:white;'>Mr. Rahul Sah</h2>" +
                        "<p style='color:white; font-size:14px;'>" +
                        "Founder & CEO of Hotel RR<br>" +
                        "With 5+ years of experience in hospitality,<br>" +
                        "he has transformed Hotel RR into one of the<br>" +
                        "most customer-friendly luxury hotels in India." +
                        "</p></div></html>"
        );
        ceoLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        ceoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        ceoCard.add(ceoLabel, BorderLayout.CENTER);






        // ---------------- HR Section ----------------
        JPanel hrCard = createRoundedPanel();
        hrCard.setBounds(20, 400, 400, 200);
        add(hrCard);

        JLabel hrLabel = new JLabel(
                "<html><div style='text-align: center;'>" +
                        "<h2 style='color:white;'>Mr. R Sah</h2>" +
                        "<p style='color:white; font-size:14px;'>" +
                        "Head of Human Resources at Hotel RR<br>" +
                        "He ensures employee well-being and growth,<br>" +
                        "building a strong and motivated workforce<br>" +
                        "that delivers the best hospitality service." +
                        "</p></div></html>"
        );
        hrLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        hrLabel.setHorizontalAlignment(SwingConstants.CENTER);
        hrCard.add(hrLabel, BorderLayout.CENTER);

        // HR Image

        ImageIcon hrImg = new ImageIcon(ClassLoader.getSystemResource("RR/rahul2.jpg"));
        Image hrResized = hrImg.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
        JLabel hrImage = new JLabel(new ImageIcon(hrResized));
        hrImage.setBounds(420, 400, 150, 200);
        add(hrImage);





        // ---------------- Manager Section ----------------
        JPanel managerCard = createRoundedPanel();
        managerCard.setBounds(1100, 100, 400, 200);
        add(managerCard);

        JLabel managerLabel = new JLabel(
                "<html><div style='text-align: center;'>" +
                        "<h2 style='color:white;'>Mr. Amit Kumar</h2>" +
                        "<p style='color:white; font-size:14px;'>" +
                        "General Manager of Hotel RR<br>" +
                        "With deep expertise in hotel operations,<br>" +
                        "he manages daily functions ensuring guests<br>" +
                        "enjoy a seamless and luxurious stay." +
                        "</p></div></html>"
        );

        managerLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        managerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        managerCard.add(managerLabel, BorderLayout.CENTER);

               // Manager Image

        ImageIcon managerImg = new ImageIcon(ClassLoader.getSystemResource("RR/rahul2.jpg"));
        Image managerResized = managerImg.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
        JLabel managerImage = new JLabel(new ImageIcon(managerResized));
        managerImage.setBounds(950, 100, 150, 200);
        add(managerImage);



        //  Panel Section

        JPanel panel = createRoundedPanel();
        panel.setBounds(1100, 400, 400, 200);
        add(panel);


        JLabel panelLabel = new JLabel(
                "<html><div style='text-align: center;'>" +
                        "<h2 style='color:white;'>Mr. Amit Kumar</h2>" +
                        "<p style='color:white; font-size:14px;'>" +
                        "General Manager of Hotel RR<br>" +
                        "With deep expertise in hotel operations,<br>" +
                        "he manages daily functions ensuring guests<br>" +
                        "enjoy a seamless and luxurious stay." +
                        "</p></div></html>"
        );

        panelLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        panelLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(panelLabel, BorderLayout.CENTER);


        // Panel Image

        ImageIcon Img = new ImageIcon(ClassLoader.getSystemResource("RR/rahul.jpg"));
        Image Resized = Img.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
        JLabel Image = new JLabel(new ImageIcon(Resized));
        Image.setBounds(950, 400, 150, 200);
        add(Image);
        


        // ---------------- Back Button ----------------
        backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
        backBtn.setBounds(700, 600, 120, 35);
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(15, 130, 140));
        backBtn.addActionListener(this);
        add(backBtn);

        // Frame settings
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Utility: Create a rounded panel
    private JPanel createRoundedPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(102, 165, 171));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            setVisible(false);
            new Hotel_Management_System();
        }
    }

    public static void main(String[] args) {
        new OurPrides();
    }
}

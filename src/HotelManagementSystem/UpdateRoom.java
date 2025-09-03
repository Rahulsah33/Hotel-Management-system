package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateRoom  extends JFrame implements ActionListener {

    Choice customer;
    JTextField AvailableText, cleaningStatusText, roomNumberText;
    JButton check, update, back;

    UpdateRoom(){


        super("Update Room Status");

        // Background Color
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Update Room Status");
        heading.setFont(new Font("Thoma", Font.PLAIN, 20));
        heading.setBounds(50, 20, 200, 30);
        heading.setForeground(Color.blue);
        add(heading);

        JLabel customerId = new JLabel("Customer Id");
        customerId.setBounds(30, 80, 100, 25);
        add(customerId);

        customer = new Choice();
        customer.setBounds(200, 80, 150, 25);
        add(customer);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("SELECT * FROM customer");

            while (resultSet.next()) {
                customer.add(resultSet.getString("id_number"));
            }
        } catch (Exception E) {
            E.printStackTrace();
        }



        JLabel roomNumber = new JLabel("Room Number");
        roomNumber.setBounds(30, 130, 100, 25);
        add(roomNumber);


        roomNumberText = new JTextField();
        roomNumberText.setBounds(200, 130, 150, 25);
        add(roomNumberText);





        JLabel Available = new JLabel("Availability");
        Available.setBounds(30, 180, 100, 25);
        add(Available);

        AvailableText = new JTextField();
        AvailableText.setBounds(200, 180, 150, 25);
        add(AvailableText);




        JLabel cleaningStatus = new JLabel("Cleaning Status");
        cleaningStatus.setBounds(30, 230, 100, 25);
        add(cleaningStatus);


        cleaningStatusText = new JTextField();
        cleaningStatusText.setBounds(200, 230, 150, 25);
        add(cleaningStatusText);



        check = new JButton("Check");
        check.setBounds(30, 330, 100, 25);
        check.setBackground(Color.black);
        check.setForeground(Color.white);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBounds(150, 330, 100, 25);
        update.setBackground(Color.black);
        update.setForeground(Color.white);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(270, 330, 100, 25);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/seventh.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 70, 500, 300);
        add(image);

        setBounds(300, 150, 980, 500);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == check) {
            String id = customer.getSelectedItem();
            try {
                DBConnection conn = new DBConnection();

                // Find the room number for this customer
                String query = "SELECT room_no FROM customer WHERE id_number = '" + id + "'";
                ResultSet rs = conn.statement.executeQuery(query);

                String roomNo = null;
                if (rs.next()) {
                    roomNo = rs.getString("room_no");
                    roomNumberText.setText(roomNo); // ✅ Show room number in text field
                }

                if (roomNo != null) {
                    // Fetch availability and cleaning status of this room
                    String roomQuery = "SELECT * FROM addroom WHERE room_no = '" + roomNo + "'";
                    ResultSet rs2 = conn.statement.executeQuery(roomQuery);

                    if (rs2.next()) {
                        AvailableText.setText(rs2.getString("availablity")); // ✅ fixed spelling
                        cleaningStatusText.setText(rs2.getString("cleaning_status"));
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "No room found for this customer.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == update) {
            String id = customer.getSelectedItem();
            String availability = AvailableText.getText();
            String cleaning = cleaningStatusText.getText();

            try {
                DBConnection conn = new DBConnection();

                // Find the room number first
                String query = "SELECT room_no FROM customer WHERE id_number = '" + id + "'";
                ResultSet rs = conn.statement.executeQuery(query);

                String roomNo = null;
                if (rs.next()) {
                    roomNo = rs.getString("room_no");
                }

                if (roomNo != null) {
                    // Update room details
                    String updateQuery = "UPDATE addroom SET availablity = '" + availability +
                            "', cleaning_status = '" + cleaning +
                            "' WHERE room_no = '" + roomNo + "'";
                    conn.statement.executeUpdate(updateQuery);

                    JOptionPane.showMessageDialog(null, "Room details updated successfully!");
                    this.setVisible(false);
                    new Reception();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

    } else if (e.getSource() == back) {
            this.setVisible(false);
            new Reception();
        }
    }



    public static void main(String[] args) {
        new UpdateRoom();

    }
}

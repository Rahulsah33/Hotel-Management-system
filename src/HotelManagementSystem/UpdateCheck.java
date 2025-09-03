package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame implements ActionListener {

    Choice customer;
    JTextField nameText, genderText, countryText, roomText, chechInTimeText, amountPaidText, amountPendingText;
    JButton check, update, back;

    UpdateCheck() {

        super("Update Check");

        // Background Color
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Update Status");
        heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
        heading.setBounds(90, 20, 200, 30);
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

        JLabel name = new JLabel("Name");
        name.setBounds(30, 120, 100, 25);
        add(name);

        nameText = new JTextField();
        nameText.setBounds(200, 120, 150, 25);
        add(nameText);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(30, 160, 100, 25);
        add(gender);

        genderText = new JTextField();
        genderText.setBounds(200, 160, 150, 25);
        add(genderText);

        JLabel country = new JLabel("Country");
        country.setBounds(30, 200, 100, 25);
        add(country);

        countryText = new JTextField();
        countryText.setBounds(200, 200, 150, 25);
        add(countryText);

        JLabel roomNo = new JLabel("Room Number");
        roomNo.setBounds(30, 240, 100, 25);
        add(roomNo);

        roomText = new JTextField();
        roomText.setBounds(200, 240, 150, 25);
        add(roomText);

        JLabel chechInTime = new JLabel("CheckIn Time");
        chechInTime.setBounds(30, 280, 100, 25);
        add(chechInTime);

        chechInTimeText = new JTextField();
        chechInTimeText.setBounds(200, 280, 150, 25);
        add(chechInTimeText);

        JLabel amountPaid = new JLabel("Amount Paid");
        amountPaid.setBounds(30, 320, 100, 25);
        add(amountPaid);

        amountPaidText = new JTextField();
        amountPaidText.setBounds(200, 320, 150, 25);
        add(amountPaidText);

        JLabel amountPending = new JLabel("Amount Pending");
        amountPending.setBounds(30, 360, 120, 25);
        add(amountPending);

        amountPendingText = new JTextField();
        amountPendingText.setBounds(200, 360, 150, 25);
        add(amountPendingText);

        check = new JButton("Check");
        check.setBounds(30, 450, 100, 25);
        check.setBackground(Color.black);
        check.setForeground(Color.white);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBounds(150, 450, 100, 25);
        update.setBackground(Color.black);
        update.setForeground(Color.white);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(270, 450, 100, 25);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/nine.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(400, 70, 500, 300);
        add(image);

        setBounds(300, 200, 980, 550);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == check) {
            String id = customer.getSelectedItem();
            String query = "SELECT * FROM customer WHERE id_number = '" + id + "'";
            try {
                DBConnection conn = new DBConnection();
                ResultSet resultSet = conn.statement.executeQuery(query);

                while (resultSet.next()) {
                    roomText.setText(resultSet.getString("room_no"));
                    nameText.setText(resultSet.getString("name"));
                    genderText.setText(resultSet.getString("gender"));
                    countryText.setText(resultSet.getString("country"));
                    chechInTimeText.setText(resultSet.getString("checkin_time"));
                    amountPaidText.setText(resultSet.getString("deposit_amount"));
                }

                //  use addroom table
                String roomNo = roomText.getText();
                String roomQuery = "SELECT * FROM addroom WHERE room_no = '" + roomNo + "'";
                ResultSet resultSet12 = conn.statement.executeQuery(roomQuery);

                if (resultSet12.next()) {
                    String price = resultSet12.getString("room_price");
                    int pendingAmount = Integer.parseInt(price) - Integer.parseInt(amountPaidText.getText());
                    amountPendingText.setText("" + pendingAmount);
                }

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == update) {
            String number = customer.getSelectedItem();
            String room = roomText.getText();
            String name = nameText.getText();
            String checkIn = chechInTimeText.getText();
            String deposit = amountPaidText.getText();
            String country = countryText.getText();
            String gender = genderText.getText();

            try {
                DBConnection conn = new DBConnection();
                String query = "UPDATE customer SET "
                        + "room_no = '" + room + "', "
                        + "name = '" + name + "', "
                        + "gender = '" + gender + "', "
                        + "country = '" + country + "', "
                        + "checkin_time = '" + checkIn + "', "
                        + "deposit_amount = '" + deposit + "' "
                        + "WHERE id_number = '" + number + "'";

                conn.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Customer details updated successfully!");


                this.setVisible(false);
                new Reception();

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource()==back) {
            this.setVisible(false);
            new Reception();

        }

    }

    public static void main(String[] args) {
        new UpdateCheck();
    }
}

package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

import java.sql.ResultSet;


public class CheckOut extends JFrame implements ActionListener {

    Choice CustomerId;
    JLabel RoomNo , checkIntime, checkOuttime;
    JButton checkOut , Back;

    CheckOut(){

        super("Check Out");



        JLabel heading = new JLabel("CheckOut");
        heading.setBounds(100,20,100, 30);
        heading.setForeground(Color.blue);
        heading.setFont(new Font("Tahoma", Font.PLAIN,20));
        add(heading);

        JLabel customerId = new JLabel("Customer Id");
        customerId.setBounds(30,80,100, 20);
        add(customerId);





        CustomerId = new Choice();
        CustomerId.setBounds(150, 80, 150, 20);
        add(CustomerId);




        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/tick.png"));
        Image i2 = i1.getImage().getScaledInstance(20,20, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Image = new JLabel(i3);
        Image.setBounds(310, 80,20,20);
        add(Image);


        JLabel roomNo = new JLabel("Room Number");
        roomNo.setBounds(30,120,100, 20);
        add(roomNo);


        RoomNo = new JLabel();
        RoomNo.setBounds(150,120,100,20);
        add(RoomNo);



        JLabel checkInTime = new JLabel("CheckIn Time");
        checkInTime.setBounds(30,160,100, 20);
        add(checkInTime);


        checkIntime = new JLabel();
        checkIntime.setBounds(150,160,100,20);
        add(checkIntime);


        JLabel checkOutTime = new JLabel("CheckOut Time");
        checkOutTime.setBounds(30,200,100, 20);
        add(checkOutTime);




        Date date = new Date();
        checkOuttime = new JLabel("" + date);
        checkOuttime.setBounds(150,200,300,20);
        add(checkOuttime);



        // Button

        checkOut = new JButton("CheckOut");
        checkOut.setBounds(30,280,100,20);
        checkOut.setBackground(Color.black);
        checkOut.setForeground(Color.white);
        checkOut.addActionListener(this);
        add(checkOut);



        Back = new JButton("Back");
        Back.setBackground(Color.black);
        Back.setForeground(Color.white);
        Back.setBounds(200, 280,100,20);
        Back.addActionListener(this);
        add(Back);




        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("SELECT * FROM customer");

            while (resultSet.next()) {
                CustomerId.add(resultSet.getString("id_number"));

                RoomNo.setText(resultSet.getString("room_no"));
                checkIntime.setText(resultSet.getString("checkin_time"));

            }
        } catch (Exception E) {
            E.printStackTrace();
        }




        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("Icons/sixth.jpg"));
        Image img2 = img1.getImage().getScaledInstance(420,250, java.awt.Image.SCALE_SMOOTH);
        ImageIcon img3 = new ImageIcon(img2);
        JLabel Image1 = new JLabel(img3);
        Image1.setBounds(350, 50,420,250);
        add(Image1);





        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(300,100,800,400);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == checkOut) {
            String selectedId = CustomerId.getSelectedItem(); //  Get selected value
  //          String query1 = "delete from customer where id_number = '" + selectedId + "'";
            String query2 = "update addroom set availablity = 'Available' where room_no = '" + RoomNo.getText() + "'";

            try {
                DBConnection conn = new DBConnection();
     //          conn.statement.executeUpdate(query1);
                conn.statement.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "CheckOut Done!");
                setVisible(false);
                new Reception();

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource()== Back) {
            setVisible(false);
            new Reception();

        }

    }

    public static void main(String[] args) {
        new CheckOut();
    }
}

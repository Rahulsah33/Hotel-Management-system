package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRooms extends JFrame  implements ActionListener {

    JTextField roomNo_text , roomPriceText;
    JComboBox availableCombo , cleanStatusCombo , bedTypeCombo;
    JButton addroom , cancel;

    AddRooms(){

        super("Add Room");

        JLabel heading = new JLabel("Add Room");
        heading.setBounds(150,20,200,20);
        heading.setFont(new Font("Tahoma" ,Font.BOLD, 20));
        add(heading);

        JLabel room_no = new JLabel("Room Number");
        room_no.setFont(new Font("Tahoma" , Font.PLAIN, 16));
        room_no.setBounds(60,80,150,20);
        add(room_no);

        roomNo_text = new JTextField();
        roomNo_text.setBounds(220,80,150,20);
        add(roomNo_text);

        JLabel roomAvailable = new JLabel("Room Status");
        roomAvailable.setBounds(60,130,150,20);
        roomAvailable.setFont(new Font("Tahoma" , Font.PLAIN, 16));
        add(roomAvailable);


        String availableOption [] = { "Available" , "Occupied" };
        availableCombo = new JComboBox<>(availableOption);
        availableCombo.setBounds(220,130,150,20);
        availableCombo.setBackground(Color.white);
        add(availableCombo);

        JLabel cleaningStatus = new JLabel("Cleaning Status");
        cleaningStatus.setBounds(60,180,150,20);
        cleaningStatus.setFont(new Font("Tahoma" , Font.PLAIN, 16));
        add(cleaningStatus);

        String roomcleaningStatus [] = {"Cleaned & Ready" , "Needs Cleaning"};
        cleanStatusCombo = new JComboBox<>(roomcleaningStatus);
        cleanStatusCombo.setBounds(220,180,150,20);
        cleanStatusCombo.setBackground(Color.white);
        add(cleanStatusCombo);

        JLabel roomPrice = new JLabel("Price");
        roomPrice.setBounds(60,230,150,20);
        roomPrice.setFont(new Font("Tahoma" , Font.PLAIN, 16));
        add(roomPrice);

        roomPriceText = new JTextField();
        roomPriceText.setBounds(220,230,150,20);
        add(roomPriceText);

        JLabel bedType = new JLabel("Bed-Type");
        bedType.setBounds(60,280,150,20);
        bedType.setFont(new Font("Tahoma" , Font.PLAIN, 16));
        add(bedType);

        String bedChoice [] = {"Single Bed" , "Double Bed"};
        bedTypeCombo = new JComboBox<>(bedChoice);
        bedTypeCombo.setBounds(220,280,150,20);
        bedTypeCombo.setBackground(Color.white);
        add(bedTypeCombo);


        addroom = new JButton("Add Room");
        addroom.setBounds(100,340,100,30);
        addroom.setForeground(Color.black);
        addroom.setBackground(Color.white);
        addroom.addActionListener(this);
        add(addroom);

        cancel= new JButton("Cancel");
        cancel.setBounds(250,340,100,30);
        cancel.setForeground(Color.black);
        cancel.setBackground(Color.white);
        cancel.addActionListener(this);
        add(cancel);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/twelve.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(400,30,500,300);
        add(image);



        // Frame Settings!

        getContentPane().setBackground(Color.gray);
        setLayout(null);
        setBounds(330,200,940,470);
        setVisible(true);






    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addroom){

            String roomNo = roomNo_text.getText();
            String available = (String) availableCombo.getSelectedItem();
            String cleaningStatus = (String) cleanStatusCombo.getSelectedItem();
            String roomPrice = roomPriceText.getText();
            String bedType = (String) bedTypeCombo.getSelectedItem();

            try {

                DBConnection conn = new DBConnection();

                String  query = "insert into addroom values ('"+roomNo+"' , '"+available+"', '"+cleaningStatus+"', '"+roomPrice+"', '"+bedType+"')";

                conn.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Room Added Successfully!");

                setVisible(false);

            }catch (Exception E) {
                E.printStackTrace();
            }


        } else if (e.getSource() == cancel) {
            setVisible(false);
        }

    }

    public static void main(String[] args) {

        new AddRooms();

    }
}

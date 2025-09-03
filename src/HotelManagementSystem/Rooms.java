package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Rooms extends JFrame implements ActionListener {

    JTable table;

    JButton back;

    Rooms() {
        super("Rooms");


        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("Icons/eight.jpg"));
        Image i1 = image.getImage().getScaledInstance(600,600, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel img = new JLabel(i2);
        img.setBounds(500,0,600,600);
        add(img);

        JLabel l1 = new JLabel("Room Number");
        l1.setBounds(0,10,100,20);
        add(l1);


        JLabel l2 = new JLabel("Availability");
        l2.setBounds(120, 10, 100,20);
        add(l2);

        JLabel l3 = new JLabel("Cleaning Status");
        l3.setBounds(200,10,100,20);
        add(l3);

        JLabel l4 = new JLabel("Price");
        l4.setBounds(330,10,100,20);
        add(l4);

        JLabel l5 = new JLabel("Bed Status");
        l5.setBounds(410,10,100,20);
        add(l5);



        table = new JTable();
        table.setBounds(0 , 40 , 500, 400);
        add(table);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("select * from addroom");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception E ){
            E.printStackTrace();
        }

        back =new JButton("Back");
        back.setBounds(200,500,100,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);





        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(300,200,1050,600);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==back){
            setVisible(false);
            new Reception();
        }
    }

    public static void main(String[] args) {
        new Rooms();
    }
}

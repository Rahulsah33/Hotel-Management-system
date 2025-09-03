package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class PickUpService extends JFrame implements ActionListener {

    JTable table;
    JButton back, search;
    Choice carType;
    JCheckBox available;

    PickUpService() {

        super("PickUp Service");

        JLabel heading = new JLabel("PickUp Services");
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        heading.setBounds(400, 30, 200, 30);
        add(heading);

        JLabel carsType = new JLabel("Car Types:");
        carsType.setBounds(50, 100, 100, 20);
        add(carsType);

        carType = new Choice();
        carType.setBounds(150,100,200,20);
        add(carType);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("SELECT car_model FROM driver");

            while (resultSet.next()) {
                carType.add(resultSet.getString("car_model"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }



        // JTable with scroll pane
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 1000, 300);
        add(scrollPane);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("SELECT * FROM driver");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }



        search = new JButton("Search");
        search.setBounds(400, 500, 100, 30);
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.addActionListener(this);
        add(search);

        back = new JButton("Back");
        back.setBounds(550, 500, 100, 30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(300, 100, 1050, 600);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search) {
            try {
                String query1 = "SELECT * FROM driver WHERE car_model = '" + carType.getSelectedItem() + "'";

                DBConnection conn = new DBConnection();
                ResultSet resultSet;

                resultSet = conn.statement.executeQuery(query1);


                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } else if (e.getSource() == back) {
            setVisible(false);
            new Reception();
        }
    }

    public static void main(String[] args) {
        new PickUpService();
    }
}

package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom  extends JFrame implements ActionListener {

    JTable table;
    JButton back , Search;
    JComboBox bedtypecombo;

    JCheckBox available;

    SearchRoom() {
        super("Search Room");

        JLabel heading = new JLabel("Search For Rooms");
        heading.setFont(new Font("Tahoma" , Font.BOLD, 20));
        heading.setBounds(400, 30,200,30);
        add(heading);

        JLabel bedType = new JLabel("Bed Type");
        bedType.setBounds(50,100,150,20);
        add(bedType);


        String str [] = {
                "Single Bed",
                "Double Bed"
        };

        bedtypecombo = new JComboBox<>(str);
        bedtypecombo.setBounds(180,100,150,20);
        bedtypecombo.setBackground(Color.white);
        add(bedtypecombo);


        available = new JCheckBox("Only Display Available");
        available.setBounds(650,100,150,20);
        available.setBackground(Color.white);
        add(available);




        // JTable with scroll pane
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 1000, 300);
        add(scrollPane);


        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("select * from addroom");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception E ){
            E.printStackTrace();
        }

        back =new JButton("Back");
        back.setBounds(400,500,100,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);


        Search =new JButton("Search");
        Search.setBounds(550,500,100,30);
        Search.setBackground(Color.black);
        Search.setForeground(Color.white);
        Search.addActionListener(this);
        add(Search);





        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(300,200,1050,600);
        setVisible(true);





    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Search) {
            try {
                String query1 = "SELECT * FROM addroom WHERE bed_type = '" + bedtypecombo.getSelectedItem() + "'";
                String query2 = "SELECT * FROM addroom WHERE availablity = 'Available' AND bed_type = '" + bedtypecombo.getSelectedItem() + "'";

                DBConnection conn = new DBConnection();
                ResultSet resultSet;

                if (available.isSelected()) {
                    resultSet = conn.statement.executeQuery(query2);
                } else {
                    resultSet = conn.statement.executeQuery(query1);
                }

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
        new SearchRoom();
    }
}

package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame implements ActionListener {
    JTable table;
    JButton back;

    Department() {
        super("Departments");

        // JTable with scroll pane
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 50, 500, 200);
        add(scrollPane);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("select * from department");

            // Automatically adds data + headings from DB
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Back button
        back = new JButton("Back");
        back.setBounds(250, 280, 100, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.black);
        back.addActionListener(this);
        add(back);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(400, 200, 600, 400);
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
        new Department();
    }
}

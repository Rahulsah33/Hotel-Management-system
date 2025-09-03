package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInformation extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    ManagerInformation() {

        super("Manager Information");

        // JTable with scroll pane
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 50, 750, 300);
        add(scrollPane);

        try {
            DBConnection conn = new DBConnection();
            ResultSet resultSet = conn.statement.executeQuery("select * from employee where job IN ('manager', 'Front Office Manager', 'Restaurant Manager', 'HR Manager', 'Hotel General Manager')");

            // Automatically adds data + headings from DB
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Back button
        back = new JButton("Back");
        back.setBounds(350, 400, 100, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.black);
        back.addActionListener(this);
        add(back);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(400, 200, 800, 500);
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
        new ManagerInformation();

    }
}

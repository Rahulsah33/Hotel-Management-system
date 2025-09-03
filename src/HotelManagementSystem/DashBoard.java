package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashBoard extends JFrame implements ActionListener {

    DashBoard() {
        super("Dashboard");

        // Background image
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Icons/third.jpg"));
        Image i2 = img.getImage().getScaledInstance(1530, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1550, 1000);
        add(image);

        // Heading text
        JLabel heading = new JLabel("THE RR HOTEL WELCOMES YOU");
        heading.setBounds(400, 30, 1000, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 45));
        heading.setForeground(Color.WHITE);
        image.add(heading);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);


        // For Hotel Management MenuBar:

        JMenu menu = new JMenu("Hotel Management");
        menu.setFont(new Font("serif", Font.PLAIN, 20));
        menuBar.add(menu);


        JMenuItem newCustomer = new JMenuItem("RECEPTION");
        newCustomer.setFont(new Font("monospaced", Font.BOLD, 15));
        newCustomer.addActionListener(this);
        menu.add(newCustomer);




        // For Admin MenuBar

        JMenu admin  = new JMenu("Admin");
        admin.setFont(new Font("serif" , Font.PLAIN,20));
        menuBar.add(admin);

        JMenuItem employee = new JMenuItem("ADD EMPLOYEE");
        employee.setFont(new Font("monospaced" ,Font.BOLD, 15));
        employee.addActionListener(this);
        admin.add(employee);

        JMenuItem addRoom = new JMenuItem("ADD ROOMS");
        addRoom.setFont(new Font("monospaced" , Font.BOLD , 15));
        addRoom.addActionListener(this);
        admin.add(addRoom);

        JMenuItem driver = new JMenuItem("ADD DRIVERS");
        driver.setFont(new Font("monospaced" , Font.BOLD, 15));
        driver.addActionListener(this);
        admin.add(driver);





        // Frame settings
        setBounds(0, 0, 1550, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("ADD EMPLOYEE")){
            new AddEmployee();
        } else if (e.getActionCommand().equals("ADD ROOMS")) {
            new AddRooms();
        } else if (e.getActionCommand().equals("ADD DRIVERS")) {
            new Driver();
        } else if (e.getActionCommand().equals("RECEPTION")) {
            new Reception();

        }


    }

    public static void main(String[] args) {
        new DashBoard();
    }
}

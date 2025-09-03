package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame implements ActionListener {

    JButton newCustomer, rooms , department, allEmployees , customerInfo, managerInfo, checkout, updateStatus , roomStatus, pickUpServices, searchRoom , logOut;

    Reception(){

        super("Reception");

        newCustomer = new JButton("New Customer Form");
        newCustomer.setBounds(10,30,200,20);
        newCustomer.setForeground(Color.black);
        newCustomer.addActionListener(this);
        add(newCustomer);

        rooms = new JButton("Rooms");
        rooms.setBounds(10,70,200,20);
        rooms.setForeground(Color.black);
        rooms.addActionListener(this);
        add(rooms);

        department  = new JButton("Department");
        department.setBounds(10, 110,200,20);
        department.setForeground(Color.black);
        department.addActionListener(this);
        add(department);

        allEmployees = new JButton("All Employees");
        allEmployees.setBounds(10,150, 200,20);
        allEmployees.setForeground(Color.black);
        allEmployees.addActionListener(this);
        add(allEmployees);

        customerInfo = new JButton("Customer Information");
        customerInfo.setBounds(10, 190,200,20);
        customerInfo.setForeground(Color.black);
        customerInfo.addActionListener(this);
        add(customerInfo);


        managerInfo = new JButton("Manager Information");
        managerInfo.setBounds(10, 230,200,20);
        managerInfo.setForeground(Color.black);
        managerInfo.addActionListener(this);
        add(managerInfo);


        checkout = new JButton("Check Out");
        checkout.setBounds(10, 270,200,20);
        checkout.setForeground(Color.black);
        checkout.addActionListener(this);
        add(checkout);

        updateStatus = new JButton("Update Status");
        updateStatus.setBounds(10, 310, 200,20);
        updateStatus.setForeground(Color.black);
        updateStatus.addActionListener(this);
        add(updateStatus);

        roomStatus = new JButton("Update Room Status");
        roomStatus.setBounds(10, 350,200,20);
        roomStatus.setForeground(Color.black);
        roomStatus.addActionListener(this);
        add(roomStatus);

        pickUpServices = new JButton("PickUp Services") ;
        pickUpServices.setBounds(10, 390,200,20);
        pickUpServices.setForeground(Color.black);
        pickUpServices.addActionListener(this);
        add(pickUpServices);

        searchRoom = new JButton("Search Room");
        searchRoom.setBounds(10, 430,200,20);
        searchRoom.setForeground(Color.black);
        searchRoom.addActionListener(this);
        add(searchRoom);

        logOut = new JButton("Log Out");
        logOut.setBounds(50 , 470, 100, 30);
        logOut.setForeground(Color.black);
        logOut.addActionListener(this);
        add(logOut);



        ImageIcon Img = new ImageIcon(ClassLoader.getSystemResource("RR/reception.png"));
        Image i2 = Img.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(250, 0, 500, 500);
        add(background);



        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(350, 100,800,570);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() ==newCustomer ){
            setVisible(false);
            new AddCustomer();
        } else if (e.getSource()==rooms) {
            setVisible(false);
            new Rooms();
        } else if (e.getSource()==department) {
            setVisible(false);
            new Department();
        } else if (e.getSource()==allEmployees) {
            setVisible(false);
            new EmployeeInformation();

        } else if (e.getSource()==managerInfo) {
            setVisible(false);
            new ManagerInformation();

        } else if (e.getSource()==customerInfo) {
            setVisible(false);
            new CustomerInformation();
        } else if (e.getSource()==searchRoom) {
            setVisible(false);
            new SearchRoom();

        } else if (e.getSource() ==updateStatus) {
            setVisible(false);
            new UpdateCheck();
        } else if (e.getSource()==roomStatus) {
            setVisible(false);
            new UpdateRoom();
        } else if (e.getSource()== pickUpServices) {
            setVisible(false);
            new PickUpService();
        } else if (e.getSource()==checkout) {
            setVisible(false);
            new CheckOut();
        } else if (e.getSource()==logOut) {
            setVisible(false);
            JOptionPane.showMessageDialog(null, "LogOut Successfully!");
            new Login();

        }

    }

    public static void main(String[] args) {
        new Reception();
    }
}

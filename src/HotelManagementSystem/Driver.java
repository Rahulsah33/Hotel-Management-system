package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Driver extends JFrame implements ActionListener {

    JTextField nameText, ageText, carCompanyText, carModelText, locationText;
    JRadioButton male, female;
    JComboBox<String> availabilityCombo;
    JButton addDriverBtn, cancelBtn;

    Driver() {
        super("Add Driver");

        // Heading
        JLabel heading = new JLabel("Add Driver");
        heading.setBounds(150, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setForeground(Color.white);
        add(heading);

        // Name
        JLabel name = new JLabel("Name:");
        name.setBounds(60, 70, 100, 20);
        name.setForeground(Color.white);
        add(name);

        nameText = new JTextField();
        nameText.setBounds(160, 70, 150, 20);
        add(nameText);

        // Age
        JLabel age = new JLabel("Age:");
        age.setBounds(60, 110, 100, 20);
        age.setForeground(Color.white);
        add(age);

        ageText = new JTextField();
        ageText.setBounds(160, 110, 150, 20);
        add(ageText);

        // Gender
        JLabel gender = new JLabel("Gender:");
        gender.setBounds(60, 150, 100, 20);
        gender.setForeground(Color.white);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(160, 150, 70, 20);
        male.setBackground(new Color(45, 78, 96));
        male.setForeground(Color.white);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(240, 150, 100, 20);
        female.setBackground(new Color(45, 78, 96));
        female.setForeground(Color.white);
        add(female);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        // Car Company
        JLabel carCompany = new JLabel("Car Company:");
        carCompany.setBounds(60, 190, 100, 20);
        carCompany.setForeground(Color.white);
        add(carCompany);

        carCompanyText = new JTextField();
        carCompanyText.setBounds(160, 190, 150, 20);
        add(carCompanyText);

        // Car Model
        JLabel carModel = new JLabel("Car Model:");
        carModel.setBounds(60, 230, 100, 20);
        carModel.setForeground(Color.white);
        add(carModel);

        carModelText = new JTextField();
        carModelText.setBounds(160, 230, 150, 20);
        add(carModelText);

        // Availability
        JLabel availability = new JLabel("Availability:");
        availability.setBounds(60, 270, 100, 20);
        availability.setForeground(Color.white);
        add(availability);

        String[] availOptions = {"Available", "Busy"};
        availabilityCombo = new JComboBox<>(availOptions);
        availabilityCombo.setBounds(160, 270, 150, 20);
        add(availabilityCombo);

        // Location
        JLabel location = new JLabel("Location:");
        location.setBounds(60, 310, 100, 20);
        location.setForeground(Color.white);
        add(location);

        locationText = new JTextField();
        locationText.setBounds(160, 310, 150, 20);
        add(locationText);

        // Buttons
        addDriverBtn = new JButton("Add Driver");
        addDriverBtn.setBounds(100, 370, 120, 30);
        addDriverBtn.setForeground(Color.black);
        addDriverBtn.setBackground(Color.white);
        addDriverBtn.addActionListener(this);
        add(addDriverBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(250, 370, 120, 30);
        cancelBtn.setForeground(Color.black);
        cancelBtn.setBackground(Color.white);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/eleven.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(400, 70, 500, 300);
        add(image);

        // Frame Settings
        getContentPane().setBackground(new Color(45, 78, 96));
        setLayout(null);
        setBounds(330, 200, 940, 500);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()== addDriverBtn) {

            String name = nameText.getText();
            String age = ageText.getText();
            String carCompany = carCompanyText.getText();
            String carModel = carModelText.getText();
            String availability = (String) availabilityCombo.getSelectedItem();
            String location = locationText.getText();


            String gender = null ;

            if (male.isSelected()) {
                gender = "male";
            } else if (female.isSelected()) {
                gender = "female";
            }

            try {

                DBConnection conn = new DBConnection();
                String query = "insert into driver values ('"+name+"', '"+age+"' , '"+gender+"', '"+carCompany+"' , '"+carModel+"' , '"+availability+"' , '"+location+"')";

                conn.statement.executeUpdate(query);

                 JOptionPane.showMessageDialog(null, "Driver Added SuccessFully!");

                 setVisible(false);

            } catch (Exception E) {
                E.printStackTrace();
            }

        } else if (e.getSource() == cancelBtn) {
            setVisible(false);

        }


    }

    public static void main(String[] args) {
        new Driver();
    }
}

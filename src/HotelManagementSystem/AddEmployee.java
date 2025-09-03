package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField nameText, ageText, phoneText, emailText, aadharText;
    JRadioButton male, female;
    JButton submit;
    JComboBox<String> jobCombo , salaryCombo;

    AddEmployee() {
        super("Add Employee");

        // NAME
        JLabel name = new JLabel("NAME");
        name.setBounds(60, 30, 100, 20);
        name.setForeground(Color.white);
        add(name);


        nameText = new JTextField();
        nameText.setBounds(160, 30, 150, 20);
        add(nameText);


        // AGE
        JLabel age = new JLabel("AGE");
        age.setBounds(60, 80, 100, 20);
        age.setForeground(Color.white);
        add(age);


        ageText = new JTextField();
        ageText.setBounds(160, 80, 150, 20);
        add(ageText);


        // GENDER
        JLabel gender = new JLabel("GENDER");
        gender.setBounds(60, 130, 100, 20);
        gender.setForeground(Color.white);
        add(gender);


        male = new JRadioButton("MALE");
        male.setBounds(160, 130, 70, 20);
        male.setBackground(new Color(45, 78, 96));
        male.setForeground(Color.white);
        add(male);


        female = new JRadioButton("FEMALE");
        female.setBounds(240, 130, 100, 20);
        female.setBackground(new Color(45, 78, 96));
        female.setForeground(Color.white);
        add(female);


        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);


        // JOB
        JLabel job = new JLabel("JOB");
        job.setBounds(60, 180, 100, 20);
        job.setForeground(Color.white);
        add(job);

        String str[] = {
                "Receptionist", "Front Office Manager", "Restaurant Manager", "Steward",
                "Room Attendant", "Housekeeping Supervisor", "Chef", "Baker",
                "HR Manager", "Sales", "Hotel General Manager"
        };

        jobCombo = new JComboBox<>(str);
        jobCombo.setBounds(160, 180, 150, 25);
        add(jobCombo);



        JLabel salary = new JLabel("SALARY");
        salary.setBounds(60,230,100,20);
        salary.setForeground(Color.white);
        add(salary);


        String str1[] = {
                "10,000", "20,000", "30,000", "50,000", "60,000"
        };

        salaryCombo = new JComboBox<>(str1);
        salaryCombo.setBounds(160,230,150,20);
        add(salaryCombo);


        JLabel phone = new JLabel("PHONE NO");
        phone.setBounds(60,280,100,20);
        phone.setForeground(Color.white);
        add(phone);


        phoneText = new JTextField();
        phoneText.setBounds(160,280,150,20);
        add(phoneText);


        JLabel aadhar = new JLabel("AADHAR NO");
        aadhar.setBounds(60,320,100,20);
        aadhar.setForeground(Color.white);
        add(aadhar);

        aadharText = new JTextField();
        aadharText.setBounds(160,320,150,20);
        add(aadharText);

        JLabel email = new JLabel("EMAIL");
        email.setBounds(60,360,100,20);
        email.setForeground(Color.white);
        add(email);

        emailText = new JTextField();
        emailText.setBounds(160,360,150,20);
        add(emailText);



        submit = new JButton("SUBMIT");
        submit.setBackground(Color.white);
        submit.setForeground(Color.black);
        submit.setBounds(100, 420,150,30);
        submit.addActionListener(this);
        add(submit);


        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Icons/tenth.jpg"));
        Image img2 = img.getImage().getScaledInstance(480, 480,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(img2);
        JLabel image = new JLabel(i3);
        image.setBounds(380, 40,450,370);
        add(image);



        // Background + Frame
        getContentPane().setBackground(new Color(45, 78, 96));
        setLayout(null);
        setBounds(350, 200, 850, 540);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameText.getText();
        String age = ageText.getText();
        String salary = (String) salaryCombo.getSelectedItem();
        String job = (String) jobCombo.getSelectedItem();
        String phoneno = phoneText.getText();
        String aadhar = aadharText.getText();
        String email = emailText.getText();



        String gender = null;

        if (male.isSelected()) {
            gender = "male";
        } else if (female.isSelected()) {
            gender = "female";
        }

        if (name.equals("") || age.equals("") || gender.equals("") || salary.equals("") || job.equals("") || phoneno.equals("") || aadhar.equals("") || email.equals("")) {
            JOptionPane.showMessageDialog(null, "Fill All the Fields!");
            return;
        }

        try {
            DBConnection conn = new DBConnection();

            String query = "insert into employee values('"+name+"', '"+age+"', '"+gender+"', '"+salary+"', '"+job+"', '"+phoneno+"', '"+aadhar+"', '"+email+"')";

            conn.statement.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Employee Added Successfully:");

            setVisible(false);


        }catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}

package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;
import java.util.Locale;
import java.util.TreeSet;

public class AddCustomer extends JFrame implements ActionListener {

    JComboBox<String> idCombo, countryCombo, roomNoCombo;
    JTextField idText, nameText , depositText;
    JRadioButton male, female;
    JButton add, back ;

    JLabel timeText;

    AddCustomer() {
        super("Add New Customer");
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("New Customer Form");
        heading.setBounds(100, 20, 300, 20);
        heading.setFont(new Font("Raleway", Font.BOLD, 20));
        add(heading);

        // ID
        JLabel id = new JLabel("Id");
        id.setBounds(100, 100, 100, 30);
        add(id);

        String id1[] = {"Aadhar Card", "Voter Card", "Passport", "Driving Licence"};
        idCombo = new JComboBox<>(id1);
        idCombo.setBounds(250, 100, 150, 20);
        idCombo.setBackground(Color.white);
        add(idCombo);

        // ID Number
        JLabel idNumber = new JLabel("Id Number");
        idNumber.setBounds(100, 140, 100, 30);
        add(idNumber);

        idText = new JTextField();
        idText.setBounds(250, 140, 150, 20);
        add(idText);

        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(100, 180, 100, 30);
        add(name);

        nameText = new JTextField();
        nameText.setBounds(250, 180, 150, 20);
        add(nameText);

        // Gender
        JLabel gender = new JLabel("Gender");
        gender.setBounds(100, 220, 150, 20);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(250, 220, 80, 20);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(330, 220, 80, 20);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup gp = new ButtonGroup();
        gp.add(male);
        gp.add(female);

        // Country
        JLabel country = new JLabel("Country");
        country.setBounds(100, 260, 100, 20);
        add(country);

        // Auto-fetch countries alphabetically
        TreeSet<String> countrySet = new TreeSet<>();
        for (String iso : Locale.getISOCountries()) {
            Locale locale = new Locale("", iso);
            countrySet.add(locale.getDisplayCountry());
        }
        countryCombo = new JComboBox<>(countrySet.toArray(new String[0]));
        countryCombo.setBounds(250, 260, 150, 20);
        add(countryCombo);

        // Room Number
        JLabel roomNo = new JLabel("Room Number");
        roomNo.setBounds(100, 300, 150, 20);
        add(roomNo);

        roomNoCombo = new JComboBox<>();
        roomNoCombo.setBounds(250, 300, 150, 20);
        add(roomNoCombo);

        try {
            DBConnection conn = new DBConnection();
            String query = "SELECT * FROM addroom where availablity = 'Available'";
            ResultSet resultSet = conn.statement.executeQuery(query);

            while (resultSet.next()) {
                roomNoCombo.addItem(resultSet.getString("room_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }



        JLabel time = new JLabel("Checkin Time");
        time.setBounds(100, 340, 150, 20);
        add(time);


        Date date = new Date();
        timeText = new JLabel("" + date);
        timeText.setBounds(250,340,200,20);
        add(timeText);


        JLabel deposit = new JLabel("Deposit Amount");
        deposit.setBounds(100,380,150,20);
        add(deposit);

        depositText = new JTextField();
        depositText.setBounds(250, 380,150,20);
        add(depositText);

        add = new JButton("Add");
        add.setBounds(120, 430,100,30);
        add.setForeground(Color.white);
        add.setBackground(Color.black);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBounds(250, 430,100,30);
        back.setForeground(Color.white);
        back.setBackground(Color.black);
        back.addActionListener(this);
        add(back);


        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("Icons/fifth.png"));
        Image i2 = i1.getImage().getScaledInstance(300,400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Image = new JLabel(i3);
        Image.setBounds(400,50,300,400);
        add(Image);





        // Frame Setting:


        setLayout(null);
        setBounds(350, 200, 800, 550);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==add) {
            String id = (String) idCombo.getSelectedItem();
            String idNumber = idText.getText();
            String name = nameText.getText();


            String gender = null;

            if (male.isSelected()){
                gender = "male";
            } else if (female.isSelected()) {
                gender = "female";
            }


            String country = (String) countryCombo.getSelectedItem();
            String roomNo = (String) roomNoCombo.getSelectedItem();
            String time = timeText.getText();
            String depositAmount = depositText.getText();


            try {
                DBConnection conn = new DBConnection();

                String query = "insert into customer values ('"+id+"', '"+idNumber+"', '"+name+"', '"+gender+"', '"+country+"' , '"+roomNo+"', '"+time+"', '"+depositAmount+"')";

                String query2 = "update addroom set availablity='Occupied' where room_no='"+roomNo+"'";

                conn.statement.executeUpdate(query);
                conn.statement.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "New Customer Added Successfully!");

                setVisible(false);
                new Reception();

            }catch (Exception E) {
                E.printStackTrace();

            }


        } else if (e.getSource()==back) {
            setVisible(false);
            new Reception();

        }

    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}

package hotel;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AddCustomer extends JFrame implements ActionListener {
    JLabel id, number,name, gender, country, room, deposit, checkin, new_custo;
    JTextField tfnumber, tfcountry, tfroom, tfdeposit,tfname;
    JLabel checkintime;
    JRadioButton male, female;
    @SuppressWarnings("rawtypes")
    JComboBox c_id,c_room;
    JButton backButton, addButton;

    AddCustomer() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(300, 100, 850, 600);

        new_custo = new JLabel("NEW CUSTOMER FORM");
        new_custo.setFont(new Font("Arial", Font.BOLD, 30));
        new_custo.setBounds(200, 30, 400, 40);
        add(new_custo);

        id = new JLabel("ID");
        id.setBounds(50, 100, 100, 30);
        id.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(id);

        String ids[] = { "Passport", "Aadhar card", "Driving license" };
        c_id = new JComboBox<>(ids);
        c_id.setBounds(250, 100, 200, 30);
        add(c_id);

        number = new JLabel("Number");
        number.setBounds(50, 150, 120, 30);
        number.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(number);

        tfnumber = new JTextField();
        tfnumber.setBounds(250, 150, 200, 30);
        add(tfnumber);

        name = new JLabel("Name");
        name.setBounds(50, 200, 120, 30);
        name.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(250, 200, 200, 30);
        add(tfname);

        gender = new JLabel("GENDER");
        gender.setBounds(50, 250, 100, 30);
        gender.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(250, 250, 80, 30);
        male.setFont(new Font("Tahoma", Font.PLAIN, 14));
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(330, 250, 80, 30);
        female.setFont(new Font("Tahoma", Font.PLAIN, 14));
        female.setBackground(Color.WHITE);
        add(female);
        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        country = new JLabel("Country");
        country.setBounds(50, 300, 120, 30);
        country.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(country);

        tfcountry = new JTextField();
        tfcountry.setBounds(250, 300, 200, 30);
        add(tfcountry);

        room = new JLabel("Room Number");
        room.setBounds(50, 350, 100, 30);
        room.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(room);

        String rooms[] = { "101","102","103","104","105","106","107","108","109","110" };
        c_room = new JComboBox<>(rooms);
        c_room.setBounds(250, 350, 200, 30);
        add(c_room);

        checkin = new JLabel("Checkin time");
        checkin.setBounds(50, 400, 120, 30);
        checkin.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(checkin);
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);

        checkintime = new JLabel(formattedDateTime);
        checkintime.setBounds(250, 400, 200, 30);
        checkintime.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(checkintime);

        deposit = new JLabel("Deposit");
        deposit.setBounds(50, 450, 120, 30);
        deposit.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(deposit);

        tfdeposit = new JTextField();
        tfdeposit.setBounds(250, 450, 200, 30);
        add(tfdeposit);

        addButton = new JButton("Add");
        addButton.setBounds(50, 500, 180, 40);
        addButton.setFont(new Font("Arial", Font.BOLD, 20));
        addButton.setForeground(Color.WHITE);
        addButton.setBackground(Color.BLACK);
        addButton.addActionListener(this);
        add(addButton);

        backButton = new JButton("Back");
        backButton.setBounds(250, 500, 180, 40);
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.BLACK);
        backButton.addActionListener(this);
        add(backButton);

        URL url;
        try {
            url = new URL("https://i.pinimg.com/1200x/df/2b/76/df2b76cc9c445fd05b5a9e2fd772d918.jpg");
            ImageIcon image = new ImageIcon(url);
            Image scaledImage = image.getImage().getScaledInstance(350, 450, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(scaledImage);

            JLabel imageLabel = new JLabel(resizedIcon);
            imageLabel.setBounds(450, 50, 350, 450);
            add(imageLabel);
            setVisible(true);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        setVisible(true);
    }

@Override
public void actionPerformed(ActionEvent e) {
    if (e.getSource() == addButton) {
        String number = tfnumber.getText();
        String name = tfname.getText();
        String country = tfcountry.getText();
        String deposit = tfdeposit.getText();

        String id = (String) c_id.getSelectedItem();
        String room = (String) c_room.getSelectedItem();  // Typo was: romm
        String gender = male.isSelected() ? "Male" : "Female";
        String checkinTime = checkintime.getText(); // Get actual string time

        try {
            Conn con = new Conn();
            String query = "INSERT INTO customers VALUES ('" + id + "','" + number + "','" + name + "','" + gender + "','" + country + "','" + room + "','" + checkinTime + "','" + deposit + "')";
            con.stmt.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Customer details added successfully");
            setVisible(false);
        } catch (Exception ea) {
            ea.printStackTrace();
        }
    } else if (e.getSource() == backButton) {
        setVisible(false); 
    }
}

    public static void main(String[] args) {
        new AddCustomer();
    }

}

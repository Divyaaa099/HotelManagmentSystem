package hotel;

import java.awt.*;
import javax.swing.*;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;


public class AddDrivers extends JFrame implements ActionListener {
    JTextField tfname, tfage,tfcar_com,tfcar_mod,tflocation;
    JLabel name, room_av, age, gender, available,car_com,car_mod,location;
    JComboBox<String> c_gender, c_av;
    JButton addButton,cancelButton;

     @SuppressWarnings({ "rawtypes", "unchecked" })
     AddDrivers() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(330, 200, 1000, 600);

        name = new JLabel("Name");
        name.setBounds(80, 60, 120, 30);
        name.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(250, 60, 150, 30);
        add(tfname);


        age = new JLabel("Age");
        age.setBounds(80, 110, 100, 30);
        age.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(age);

        tfage = new JTextField();
        tfage.setBounds(250, 110, 150, 30);
        add(tfage);

        gender = new JLabel("Gender");
        gender.setBounds(80, 160, 100, 30);
        gender.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(gender);

        String m_f[] = {"male","female" };
        c_gender = new JComboBox(m_f);
        c_gender.setBounds(250, 160, 150, 30);
        add(c_gender);

        car_com = new JLabel("Car Company");
        car_com.setBounds(80, 210, 160, 30);
        car_com.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(car_com);

        tfcar_com = new JTextField();
        tfcar_com.setBounds(250, 210, 150, 30);
        add(tfcar_com);

        car_mod = new JLabel("Car model");
        car_mod.setBounds(80, 260, 150, 30);
        car_mod.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(car_mod);

        tfcar_mod = new JTextField();
        tfcar_mod.setBounds(250, 260, 150, 30);
        add(tfcar_mod);

        available = new JLabel("Availabel");
        available.setBounds(80, 310, 100, 30);
        available.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(available);

        String a_na[] = {"Available", "not available"};
        c_av = new JComboBox<>(a_na);
        c_av.setBounds(250, 310, 150, 30);
        add(c_av);

        location = new JLabel("Location");
        location.setBounds(80, 360, 100, 30);
        location.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(location);

        tflocation = new JTextField();
        tflocation.setBounds(250, 360, 150, 30);
        add(tflocation);

        
         URL url;
        try {
            url = new URL("https://i.pinimg.com/736x/be/ec/24/beec245c9f6f96fc44387e642295ce3a.jpg");
            ImageIcon imageIcon = new ImageIcon(url);
            Image scaledImage = imageIcon.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH); // change width/height as needed
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            JLabel imageLabel = new JLabel(scaledIcon);
            imageLabel.setBounds(500, 20, 400, 500); // same as image size
            add(imageLabel);
            setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }   

    addButton = new JButton("Add Driver");
    addButton.setBounds(70, 460, 150, 40);
    addButton.setFont(new Font("Arial", Font.BOLD, 20));
    addButton.setForeground(Color.WHITE);
    addButton.setBackground(Color.BLACK);
    addButton.addActionListener(this);
    add(addButton);

    cancelButton = new JButton("Cancel");
    cancelButton.setBounds(250, 460, 150, 40);
    cancelButton.setFont(new Font("Arial", Font.BOLD, 20));
    cancelButton.setForeground(Color.WHITE);
    cancelButton.setBackground(Color.BLACK);
    cancelButton.addActionListener(this);
    add(cancelButton); 
    setVisible(true);
    }


   public void actionPerformed(ActionEvent e) {
    if (e.getSource() == addButton) {
        String name = tfname.getText();
        String age = tfage.getText();
        String car_com = tfcar_com.getText();
        String car_mod = tfcar_mod.getText();
        String location = tflocation.getText();

        String gender = (String) c_gender.getSelectedItem();
        String available = (String) c_av.getSelectedItem();

        try {
            Conn con = new Conn();
            String query = "INSERT INTO drivers VALUES ('" + name + "','" + age + "','" + gender + "','" + car_com + "','" + car_mod + "','" + available + "','"+location+"')";
            con.stmt.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Driver added successfully");
            setVisible(false);
        } catch (Exception ea) {
            ea.printStackTrace();
        }
    } else if (e.getSource() == cancelButton) {
        setVisible(false); // or dispose();
    }
}

    public static void main(String[] args) {
        new AddDrivers();
    }
}

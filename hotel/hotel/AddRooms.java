package hotel;

import java.awt.*;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.net.URL;


public class AddRooms extends JFrame implements ActionListener {
    JTextField tfroom, tfprice;
    JLabel room, room_av, cleaning, price, bed;
    JComboBox<String> av, c_clean, c_bed;
    JButton addButton,cancelButton;

    AddRooms() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(330, 200, 940, 500);

        room = new JLabel("Room Number");
        room.setBounds(80, 60, 120, 30);
        room.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(room);

        tfroom = new JTextField();
        tfroom.setBounds(250, 60, 150, 30);
        add(tfroom);

        room_av = new JLabel("Available");
        room_av.setBounds(80, 110, 100, 30);
        room_av.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(room_av);

        String yes_no[] = {"Available", "Not Available"};
        av = new JComboBox<>(yes_no);
        av.setBounds(250, 110, 150, 30);
        add(av);

        cleaning = new JLabel("Cleaning Status");
        cleaning.setBounds(80, 160, 150, 30);
        cleaning.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(cleaning);

        String clean[] = {"Clean", "Dirty"};
        c_clean = new JComboBox<>(clean);
        c_clean.setBounds(250, 160, 150, 30);
        add(c_clean);

        price = new JLabel("Price");
        price.setBounds(80, 210, 100, 30);
        price.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(price);

        tfprice = new JTextField();
        tfprice.setBounds(250, 210, 150, 30);
        add(tfprice);

        bed = new JLabel("Bed Type");
        bed.setBounds(80, 260, 100, 30);
        bed.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(bed);

        String beds[] = {"Single Bed", "Double Bed"};
        c_bed = new JComboBox<>(beds);
        c_bed.setBounds(250, 260, 150, 30);
        add(c_bed);

        URL url;
        try {
            url = new URL("https://i.pinimg.com/1200x/60/3d/01/603d01a5ba24fc6700ccc9eb3bc12f6f.jpg");
            ImageIcon image=new ImageIcon(url);
            JLabel imageLabel = new JLabel(image);
            imageLabel.setBounds(500,20,350,400);
            add(imageLabel);
            setVisible(true);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }   

    addButton = new JButton("Add Room");
    addButton.setBounds(70, 350, 150, 40);
    addButton.setFont(new Font("Arial", Font.BOLD, 20));
    addButton.setForeground(Color.WHITE);
    addButton.setBackground(Color.BLACK);
    addButton.addActionListener(this);
    add(addButton);

    cancelButton = new JButton("Cancel");
    cancelButton.setBounds(250, 350, 150, 40);
    cancelButton.setFont(new Font("Arial", Font.BOLD, 20));
    cancelButton.setForeground(Color.WHITE);
    cancelButton.setBackground(Color.BLACK);
    cancelButton.addActionListener(this);
    add(cancelButton); 
    setVisible(true);
    }


   public void actionPerformed(ActionEvent e) {
    if (e.getSource() == addButton) {
        String room = tfroom.getText();
        String price = tfprice.getText();

        String room_av = (String) av.getSelectedItem();
        String cleaning = (String) c_clean.getSelectedItem();
        String bed = (String) c_bed.getSelectedItem();

        try {
            Conn con = new Conn();
            String query = "INSERT INTO rooms VALUES ('" + room + "','" + room_av + "','" + cleaning + "','" + price + "','" + bed + "')";
            con.stmt.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Room details added successfully");
            setVisible(false);
        } catch (Exception ea) {
            ea.printStackTrace();
        }
    } else if (e.getSource() == cancelButton) {
        setVisible(false); 
    }
}

    public static void main(String[] args) {
        new AddRooms();
    }
}

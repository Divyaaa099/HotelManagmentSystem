package hotel;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.awt.Font;

public class DashBoared extends JFrame {

    public DashBoared() {
        setBounds(0, 0, 2000, 1000);
        setLayout(null);

        try {
            URL url = new URL("https://i.pinimg.com/736x/e6/e2/5a/e6e25a8d1b1e005b39a8ca72b39f8347.jpg");
            ImageIcon image = new ImageIcon(url);

            Image scaledImage = image.getImage().getScaledInstance(2000, 1000, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(scaledImage);

            JLabel labelimage = new JLabel(resizedIcon);
            labelimage.setBounds(0, 0, 1600, 900);
            add(labelimage);

            JLabel text = new JLabel("THE TAJ GROUP WELCOMES YOU...");
            text.setBounds(400, 80, 900, 60);
            text.setForeground(Color.WHITE);
            text.setFont(new Font("serif", Font.PLAIN, 50));
            labelimage.add(text);

        } catch (Exception e) {
            e.printStackTrace();
        }

        JMenuBar menuBar = new JMenuBar();
        menuBar.setPreferredSize(new Dimension(0, 40));
        menuBar.add(Box.createHorizontalStrut(10));

        // HOTEL MANAGEMENT Menu
        JMenu hotel = new JMenu("HOTEL MANAGEMENT");
        hotel.setFont(new Font("Arial", Font.BOLD, 15));
        hotel.setForeground(Color.BLACK);
        menuBar.add(hotel);
        setJMenuBar(menuBar);

        JMenuItem reception = new JMenuItem("RECEPTION");
        hotel.add(reception);

        // ADMIN Menu
        JMenu admin = new JMenu("ADMIN");
        admin.setFont(new Font("Arial", Font.BOLD, 15));
        admin.setForeground(Color.BLACK);
        menuBar.add(admin);

        JMenuItem addEmployees = new JMenuItem("ADD EMPLOYEES");
        admin.add(addEmployees);
        JMenuItem addRooms = new JMenuItem("ADD ROOMS");
        admin.add(addRooms);
        JMenuItem addDrivers = new JMenuItem("ADD DRIVERS");
        admin.add(addDrivers);

        // Action Listeners for menu items
        reception.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Reception();
            }
        });

        addEmployees.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
            }
        });

        addRooms.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AddRooms();
            }
        });

        addDrivers.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AddDrivers();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new DashBoared();
    }
}

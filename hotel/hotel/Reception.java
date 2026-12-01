package hotel;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Reception extends JFrame implements ActionListener {
    JButton new_cus, rooms, department, employess, customer_info, manager_info, checkout, update, room_status, pickup, search_room,logout;
    JLabel  image_label;
    ImageIcon image;

    Reception(){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setBounds(330, 100, 950, 800);  

        JLabel reception=new JLabel("RECEPTION");
        reception.setFont(new Font("Arial", Font.BOLD, 50));
        reception.setBounds(400, 30, 300, 40);
        add(reception);

        new_cus=new JButton("New Customer Form");
        new_cus.setBounds(50, 100, 250, 40);
        new_cus.setBackground(Color.BLACK);
        new_cus.setForeground(Color.WHITE);
        new_cus.setFont(new Font("Tahoma", Font.BOLD, 17));
        new_cus.addActionListener(this);
        add(new_cus);

        rooms=new JButton("Rooms");
        rooms.setBounds(50, 150, 250, 40);
        rooms.setBackground(Color.BLACK);
        rooms.setForeground(Color.WHITE);
        rooms.setFont(new Font("Tahoma", Font.BOLD, 17));
        rooms.addActionListener(this);
        add(rooms);

        department=new JButton("Department");
        department.setBounds(50, 200, 250, 40);
        department.setBackground(Color.BLACK);
        department.setForeground(Color.WHITE);
        department.setFont(new Font("Tahoma", Font.BOLD, 17));
        department.addActionListener(this);
        add(department);

        employess=new JButton("All Employees");
        employess.setBounds(50, 250, 250, 40);
        employess.setBackground(Color.BLACK);
        employess.setForeground(Color.WHITE);
        employess.setFont(new Font("Tahoma", Font.BOLD, 17));
        employess.addActionListener(this);
        add(employess);

        customer_info=new JButton("Customer info");
        customer_info.setBounds(50, 300, 250, 40);
        customer_info.setBackground(Color.BLACK);
        customer_info.setForeground(Color.WHITE);
        customer_info.setFont(new Font("Tahoma", Font.BOLD, 17));
        customer_info.addActionListener(this);
        add(customer_info);

        manager_info=new JButton("Manager info");
        manager_info.setBounds(50, 350, 250, 40);
        manager_info.setBackground(Color.BLACK);
        manager_info.setForeground(Color.WHITE);
        manager_info.setFont(new Font("Tahoma", Font.BOLD, 17));
        manager_info.addActionListener(this);
        add(manager_info);

        checkout=new JButton("Checkout");
        checkout.setBounds(50, 400, 250, 40);
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.setFont(new Font("Tahoma", Font.BOLD, 17));
        checkout.addActionListener(this);
        add(checkout);

        update=new JButton("Update Status");
        update.setBounds(50, 450, 250, 40);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setFont(new Font("Tahoma", Font.BOLD, 17));
        update.addActionListener(this);
        add(update);

        room_status=new JButton("Update Room Status");
        room_status.setBounds(50, 500, 250, 40);
        room_status.setBackground(Color.BLACK);
        room_status.setForeground(Color.WHITE);
        room_status.setFont(new Font("Tahoma", Font.BOLD, 17));
        room_status.addActionListener(this);
        add(room_status);

        pickup=new JButton("Pickup Service");
        pickup.setBounds(50, 550, 250, 40);
        pickup.setBackground(Color.BLACK);
        pickup.setForeground(Color.WHITE);
        pickup.setFont(new Font("Tahoma", Font.BOLD, 17));
        pickup.addActionListener(this);
        add(pickup);

        search_room=new JButton("Search Room");
        search_room.setBounds(50, 600, 250, 40);
        search_room.setBackground(Color.BLACK);
        search_room.setForeground(Color.WHITE);
        search_room.setFont(new Font("Tahoma", Font.BOLD, 17));
        search_room.addActionListener(this);
        add(search_room);

        logout=new JButton("Logout");
        logout.setBounds(50, 650, 250, 40);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma", Font.BOLD, 17));
        logout.addActionListener(this);
        add(logout);

        // ... rest of your buttons code stays the same ...

        URL url;
        try {
            url = new URL("https://i.pinimg.com/736x/46/92/f8/4692f8757602a2d05a1b54cfbd2c25fd.jpg");
            ImageIcon image=new ImageIcon(url);
            JLabel imageLabel = new JLabel(image);
            imageLabel.setBounds(350,100,550,540);
            add(imageLabel);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        setVisible(true); 
     } 

    @Override   
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == new_cus){
            new AddCustomer(); // open the AddCustomer form
        }
    }

    public static void main(String[] args){
        new Reception();
    }
}

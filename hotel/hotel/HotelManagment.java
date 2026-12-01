package hotel;


import java.net.URL;
import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


import java.awt.Font;
import java.awt.event.*;  

public class HotelManagment extends JFrame implements ActionListener{
   JLabel text;
  HotelManagment() {
    try {
      setSize(2000, 1000);
      setLayout(null);

      URL url = new URL("https://i.pinimg.com/1200x/a1/6c/60/a16c603829b603f316c0b666c5ee1a75.jpg");
      ImageIcon image = new ImageIcon(url);

      Image scaledImage = image.getImage().getScaledInstance(2000, 1000, Image.SCALE_SMOOTH);
      ImageIcon resizedIcon = new ImageIcon(scaledImage);

      JLabel labelImage = new JLabel(resizedIcon);
      labelImage.setBounds(15, 15, 1500, 800);
      add(labelImage);



      text = new JLabel("THE  TAJ  HOTEL...");
      text.setBounds(60, 80, 1000, 40);
      text.setForeground(Color.WHITE);
      text.setFont(new Font("serif", Font.PLAIN, 40));
      labelImage.add(text);



      JButton next = new JButton("NEXT");
      next.setBounds(1300, 700, 150, 50);
      next.setFont(new Font("serif", Font.BOLD, 20));
      next.setBackground(Color.lightGray);
      next.addActionListener(this);
      labelImage.add(next);
    }

    catch (Exception e) {
      e.printStackTrace();
    }

    setVisible(true);

    // while (true) {
    //   text.setVisible(false);
    //   try{
    //     Thread.sleep(500);
    //   }
    //   catch(Exception e){
    //     e.printStackTrace();
    //   }
      
    //   text.setVisible(true);
    // }
  }

  public void actionPerformed(ActionEvent ae){
  setVisible(false);  
  new Login();

  }
  public static void main(String[] args) {
    new HotelManagment();
  }
}
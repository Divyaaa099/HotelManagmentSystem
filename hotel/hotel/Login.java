package hotel;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.awt.Font;

public class Login extends JFrame implements ActionListener {

  JTextField username;
  JPasswordField password;
  JButton loginButton, cancelButton;

  Login() {
    getContentPane().setBackground(Color.WHITE);
    setBounds(500, 100, 850, 600);
    setLayout(null);

    JLabel login = new JLabel("THE TAJ HOTEL");
    login.setBounds(250, 80, 500, 50);
    login.setFont(new Font("Arial", Font.BOLD, 40));
    add(login);

    JLabel user = new JLabel("Username:");
    user.setBounds(80, 200, 100, 40);
    user.setFont(new Font("Arial", Font.BOLD, 16));
    add(user);

    username = new JTextField("");
    username.setBounds(200, 200, 200, 30);
    username.setFont(new Font("Arial", Font.PLAIN, 12));
    username.setForeground(Color.GRAY);
    Border border = BorderFactory.createLineBorder(Color.GRAY, 1);
    username.setBorder(border);
    add(username);

    JLabel pass = new JLabel("Password:");
    pass.setBounds(80, 300, 100, 40);
    pass.setFont(new Font("Arial", Font.BOLD, 16));
    add(pass);

    password = new JPasswordField("");
    password.setBounds(200, 300, 200, 30);
    password.setFont(new Font("Arial", Font.PLAIN, 12));
    password.setForeground(Color.GRAY);
    password.setBorder(border);
    add(password);

    loginButton = new JButton("Sign Up");
    loginButton.setBounds(250, 420, 120, 40);
    loginButton.setFont(new Font("Arial", Font.BOLD, 20));
    loginButton.setForeground(Color.WHITE);
    loginButton.setBackground(Color.BLACK);
    loginButton.addActionListener(this);
    add(loginButton);

    cancelButton = new JButton("Cancel");
    cancelButton.setBounds(400, 420, 100, 40);
    cancelButton.setFont(new Font("Arial", Font.BOLD, 20));
    cancelButton.setForeground(Color.WHITE);
    cancelButton.setBackground(Color.BLACK);
    cancelButton.addActionListener(this);
    add(cancelButton);

    try {
      @SuppressWarnings("deprecation")
      URL url = new URL("https://i.pinimg.com/736x/f9/2b/39/f92b399166e364cefcee69359223526a.jpg");
      ImageIcon image = new ImageIcon(url);
      JLabel imageLabel = new JLabel(image);
      imageLabel.setBounds(500, 120, 300, 400);
      add(imageLabel);
    } catch (Exception e) {
      e.printStackTrace();
    }

    setVisible(true);
  }

  @Override
  public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == loginButton) {
      String userr = username.getText();
      String passs = password.getText();

      try {
        String query = "SELECT * FROM users WHERE username = '" + userr + "' AND password = '" + passs + "'";
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel", "root",
            "vyapak");
        java.sql.Statement stmt = con.createStatement();
        java.sql.ResultSet rs = stmt.executeQuery(query);

        if (rs.next()) {
          System.out.println("Login successful");
          new DashBoared();
          setVisible(false);
        } else {
          System.out.println("Login failed");
          JOptionPane.showMessageDialog(null, "Invalid username or password");
        }

        rs.close();
        stmt.close();
        con.close();

      } catch (Exception e) {
        e.printStackTrace();
      }

    } else if (ae.getSource() == cancelButton) {
      setVisible(false);
    }
  }

  public static void main(String[] args) {
    new Login();
  }
}

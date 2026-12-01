package hotel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class AddEmployee extends JFrame implements ActionListener{
    
    JTextField tfname,tfage,tfsalary,tfphone,tfemail,tfadhar;
    JLabel name,age,gender,job,salary,phone,email,adhar;
    JButton submit;
    JComboBox<String> cjob;
    JRadioButton male,female;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    AddEmployee() {
        setLayout(null);
        setBounds(350, 200, 900, 700);
        getContentPane().setBackground(Color.WHITE);

        name = new JLabel("NAME");
        name.setBounds(80, 60, 100, 30);
        name.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(200, 60, 150, 30);
        add(tfname);

        age = new JLabel("AGE");
        age.setBounds(80, 110, 100, 30);
        age.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(age);

        tfage = new JTextField();
        tfage.setBounds(200, 110, 150, 30);
        add(tfage);

        gender = new JLabel("GENDER");
        gender.setBounds(80, 160, 100, 30);
        gender.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(200, 160, 70, 30);
        male.setFont(new Font("Tahoma", Font.PLAIN, 14));
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(280, 160, 80, 30);
        female.setFont(new Font("Tahoma", Font.PLAIN, 14));
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup bg=new ButtonGroup();
        bg.add(male);
        bg.add(female);

        job = new JLabel("JOB");
        job.setBounds(80, 210, 100, 30);
        job.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(job);

        String jobs[] = { "Front Desk Clerks", "Porters", "Housekeeping", "Kitchen Staff", "Room Service" };
        cjob = new JComboBox(jobs);
        cjob.setBounds(200, 210, 150, 30);
        add(cjob);

        salary = new JLabel("SALARY");
        salary.setBounds(80, 260, 100, 30);
        salary.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(salary);

        tfsalary = new JTextField();
        tfsalary.setBounds(200, 260, 150, 30);
        add(tfsalary);

        phone = new JLabel("PHONE");
        phone.setBounds(80, 310, 100, 30);
        phone.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(phone);

        tfphone = new JTextField();
        tfphone.setBounds(200, 310, 150, 30);
        add(tfphone);

        email = new JLabel("EMAIL");
        email.setBounds(80, 360, 100, 30);
        email.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(email);

        tfemail = new JTextField();
        tfemail.setBounds(200, 360, 150, 30);
        add(tfemail);

        adhar = new JLabel("ADHAR NO.");
        adhar.setBounds(80, 410, 100, 30);
        adhar.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(adhar);

        tfadhar = new JTextField();
        tfadhar.setBounds(200, 410, 150, 30);
        add(tfadhar);

        submit=new JButton("SUBMIT");
        submit.setBounds(150, 480, 200, 40);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Tahoma", Font.BOLD, 17));
        submit.addActionListener(this);
        add(submit);

        URL url;
        try {
            url = new URL("https://i.pinimg.com/736x/23/01/95/2301952acb4e05df2e8a43a719298266.jpg");
            ImageIcon image=new ImageIcon(url);
            JLabel imageLabel = new JLabel(image);
            imageLabel.setBounds(400,0,400,600);
            add(imageLabel);
            setVisible(true);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }   

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name=tfname.getText();
        String age=tfage.getText();
        String salary=tfsalary.getText();
        String phone=tfphone.getText();
        String email=tfemail.getText();
        String adhar=tfadhar.getText();

        String gender=null;
        if(male.isSelected()){
            gender="Male";
        }
        else{
            gender="Female";
        }
        
        String job=(String)cjob.getSelectedItem();
        try{
          Conn con=new Conn();
          String query = "INSERT INTO employee VALUES ('" + name + "','" + age + "','" + gender + "','" + job + "','" + salary + "','" + email + "','" + adhar + "')";
          con.stmt.executeUpdate(query);

          JOptionPane.showMessageDialog(null, "Employee added successfully");
          setVisible(false);
        }
        catch(Exception ea){
            ea.printStackTrace();
        }
        
    }
    public static void main(String[] args) {
        new AddEmployee();
    }


}

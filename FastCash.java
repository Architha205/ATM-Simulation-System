package bank.management.system;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;


public class FastCash extends JFrame implements ActionListener {

    String pin;
    JButton b1,b2,b3,b4,b5,b6,b7;
    FastCash(String pin){
        this.pin = pin;


    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png")); 
    Image i2 = i1.getImage().getScaledInstance(1250, 620,Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel l3 = new JLabel(i3);
    l3.setBounds(0,0,1250,620);
    add(l3);

    JLabel label = new JLabel("SELECT WITHDRAWL AMOUNT");
    label.setBounds(360,130,700,35);
    label.setForeground(Color.WHITE);
    label.setFont(new Font("System", Font.BOLD,20));
    l3.add(label);

    b1 = new JButton("Rs. 100");
    b1.setForeground(Color.WHITE);
    b1.setBackground(new Color(65,125,128));
    b1.setBounds(330,200,150,28);
    b1.addActionListener(this);
    l3.add(b1);

    b2 = new JButton("Rs. 500");
    b2.setForeground(Color.WHITE);
    b2.setBackground(new Color(65,125,128));
    b2.setBounds(528,200,160,28);
    b2.addActionListener(this);
    l3.add(b2);

    b3 = new JButton("Rs. 1000");
    b3.setForeground(Color.WHITE);
    b3.setBackground(new Color(65,125,128));
    b3.setBounds(330,235,150,28);
    b3.addActionListener(this);
    l3.add(b3);

    b4 = new JButton("Rs. 2000");
    b4.setForeground(Color.WHITE);
    b4.setBackground(new Color(65,125,128));
    b4.setBounds(528,235,160,28);
    b4.addActionListener(this);
    l3.add(b4);

    b5 = new JButton("Rs. 5000");
    b5.setForeground(Color.WHITE);
    b5.setBackground(new Color(65,125,128));
    b5.setBounds(330,270,150,28);
    b5.addActionListener(this);
    l3.add(b5);

    b6 = new JButton("Rs. 10,000");
    b6.setForeground(Color.WHITE);
    b6.setBackground(new Color(65,125,128));
    b6.setBounds(528,270,160,28);
    b6.addActionListener(this);
    l3.add(b6);

    b7 = new JButton("BACK");
    b7.setForeground(Color.WHITE);
    b7.setBackground(new Color(65,125,128));
    b7.setBounds(528,305,160,28);
    b7.addActionListener(this);
    l3.add(b7);

   
   
   
    setLayout(null);
    setSize(1550,1080);
    setLocationRelativeTo(null);
    setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e){
       
        if(e.getSource()==b7){
        setVisible(false);
        new Main_Class(pin);
       }else{
        String amount = ((JButton)e.getSource()).getText().substring(4); 
        cons c = new cons();
        Date date = new Date();
        
        try {
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin ='"+pin+"' ");
            int balance = 0;
            while(resultSet.next()){
                if(resultSet.getString("type").equals("Deposit")){
                    balance +=  Integer.parseInt(resultSet.getString("amount"));
                }else{
                    balance -=  Integer.parseInt(resultSet.getString("amount"));
                }
            }//String num = "17";

            if(e.getSource()!= b7 && balance <Integer.parseInt(amount)){
                JOptionPane.showConfirmDialog(null, "Insufficient Balance");
                return ;
            }
           c.statement.executeUpdate("inset into bank values('"+date+"','withdrawl','"+amount+"')");
           JOptionPane.showMessageDialog(null, "Rs." +amount+ "Debited Successfully");

        } catch (Exception E) {
            E.printStackTrace();
            
        }
        setVisible(false);
        new Main_Class(pin);
       }
    

    }
    public static void main(String[] args) {
        new FastCash("");
    }
}

package bank.management.system;

import javax.naming.spi.DirStateFactory.Result;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import com.mysql.cj.protocol.Resultset;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;



 class BalanceEnquiry extends JFrame implements ActionListener{

    String pin;
    JLabel label2;
    JButton b1;

    BalanceEnquiry(String pin){
        this.pin = pin;

    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png")); 
    Image i2 = i1.getImage().getScaledInstance(1250, 620,Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel l3 = new JLabel(i3);
    l3.setBounds(0,0,1250,620);
    add(l3);

   JLabel label1 = new JLabel("YOUR CURRENT BALANCE is Rs.");
    label1.setForeground(Color.WHITE);
    label1.setFont(new Font("System",Font.BOLD,14));
    label1.setBounds(370,130,300,35);
    l3.add(label1);

    label2 = new JLabel();
    label2.setForeground(Color.WHITE);
    label2.setFont(new Font("System",Font.BOLD,14));
    label2.setBounds(370,160,300,35);
    l3.add(label2);

     b1 = new JButton("BACK");
     b1.setBounds(535,300,150,30);
     b1.setBackground(new Color(65,125,128));
     b1.setForeground(Color.WHITE);
     b1.addActionListener(this);
     l3.add(b1);

     int balance = 0;
     try{
        cons c = new cons();
       ResultSet resultSet = c.statement.executeQuery("Select * from bank where pin ='"+pin+"'");
        while (resultSet.next()) {
           
                if(resultSet.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(resultSet.getString("amount"));
                }else{
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
                
            }
            
     }catch(Exception e){
        e.printStackTrace();
     }

     label2.setText(""+balance);


    setLayout(null);
    setSize(1550,1080);
    setLocationRelativeTo(null);
    setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {

        setVisible(false);
        new Main_Class(pin);
        
    }


    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
    
}

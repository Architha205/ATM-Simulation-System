package bank.management.system;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import bank.management.system.cons;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

class Deposit extends JFrame implements ActionListener {

    String pin;

    TextField textField;

    JButton b1,b2;

    Deposit(String pin){
        
        this.pin =pin;

    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png")); 
    Image i2 = i1.getImage().getScaledInstance(1250, 620,Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel l3 = new JLabel(i3);
    l3.setBounds(0,0,1250,620);
    add(l3);

    JLabel label1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSITE");
    label1.setForeground(Color.WHITE);
    label1.setFont(new Font("System",Font.BOLD,14));
    label1.setBounds(370,130,300,35);
    l3.add(label1);

     textField = new TextField();
     textField.setBackground(new Color(65,125,128));
     textField.setForeground(Color.WHITE);
     textField.setBounds(360,180,320,25);
     textField.setFont(new Font("Raleway",Font.BOLD,22));
     l3.add(textField);

     b1 = new JButton("DEPOSIT");
     b1.setBounds(520,250,150,35);
     b1.setBackground(new Color(65,125,128));
     b1.setForeground(Color.WHITE);
     b1.addActionListener(this);
     l3.add(b1);

     b2 = new JButton("BACK");
     b2.setBounds(520,300,150,35);
     b2.setBackground(new Color(65,125,128));
     b2.setForeground(Color.WHITE);
     b2.addActionListener(this);
     l3.add(b2);


        setLayout(null);
        setSize(1550,1080);
        setLocationRelativeTo(null);
        setVisible(true);
    }
@Override
public void actionPerformed(ActionEvent e) {
    try{
    String amount = textField.getText();
     Date date = new Date();
   


    if(e.getSource()==b1){
         if(textField.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pelase enter the Amount you want to Deposite");
         }else{
            cons c = new cons();
            c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
            JOptionPane.showMessageDialog(null, "Rs. "+amount+" Deposited Successfully");
            setVisible(false);
            new Main_Class(pin);
         }
    }else if(e.getSource()==b2){
        setVisible(false);
        new Main_Class(pin);
    }
    
}catch(Exception E){
    E.printStackTrace();
}

}
public static void main(String[] args) {
        new Deposit("");
    }
}

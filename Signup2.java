package bank.management.system;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.font.FontRenderContext;


public class Signup2 extends JFrame implements ActionListener {

    JComboBox combBox,combBox2,combBox3 ,combBox4 ,combBox5;

    JTextField textPan,textAadhar;
JRadioButton r1,r2 ,e1,e2;
JButton next;
    String formno;
    
    Signup2(String formno){

        super("Application Form");
        
        
        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);
        ImageIcon i3 =new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5, 100, 100);
        add(image);

        this.formno = formno;

        JLabel l1 = new JLabel("Page 2 :-");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(300,30,600,40) ;
        add(l1);

        JLabel l2 =  new JLabel("Additional Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(300, 60, 600, 40);
        add(l2);

        JLabel l3 = new JLabel("Religion : ");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100,120,100,30);
        add(l3);

        String religion[]={"Hindu","Muslim","Sikh","Other"};
        combBox = new  JComboBox(religion);
        combBox.setBackground(new Color(252,208,76));
        combBox.setFont(new Font("Raleway",Font.BOLD,14 ));
        combBox.setBounds(350, 120,320,30);
        add(combBox);
   
        JLabel l4 = new JLabel("Category : ");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(100,170,100,30);
        add(l4);

        String Category[]={"General","OBC","SC","ST","Other"};
        combBox2 = new JComboBox(Category);
        combBox2.setBackground(new Color(252,208,76));
        combBox2.setFont(new Font("Raleway",Font.BOLD,14 ));
        combBox2.setBounds(350, 170,320,30);
        add(combBox2);

        JLabel l5 = new JLabel("Income : ");
        l5.setFont(new Font("Raleway", Font.BOLD, 18));
        l5.setBounds(100,220,100,30);
        add(l5);

        String  Income[]={"Null","<1,50,000","<2,50,000","5,00,000","Upto 10,00,000","Above 10,00,000"};
        combBox3 = new JComboBox(Income);
        combBox3.setBackground(new Color(252,208,76));
        combBox3.setFont(new Font("Raleway",Font.BOLD,14 ));
        combBox3.setBounds(350, 220,320,30);
        add(combBox3);

        JLabel l6 = new JLabel("Education : ");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(100,270,150,30);
        add(l6);

        String  Education[]={"Non-Graduate","Graduate","Post-Graduate","Doctrate","Other"};
        combBox4 = new JComboBox(Education);
        combBox4.setBackground(new Color(252,208,76));
        combBox4.setFont(new Font("Raleway",Font.BOLD,14 ));
        combBox4.setBounds(350, 270,320,30);
        add(combBox4);

        JLabel l7 = new JLabel("Occupation : ");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(100,340,150,30);
        add(l7);

        String  Occupation[]={"Salaried","Self-Employed","Business","Reteried","Other"};
        combBox5 = new JComboBox(Occupation);
        combBox5.setBackground(new Color(252,208,76));
        combBox5.setFont(new Font("Raleway",Font.BOLD,14 ));
        combBox5.setBounds(350, 340,320,30);
        add(combBox5);

        JLabel l8 = new JLabel("PAN Number : ");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(100,390,150,30);
        add(l8);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway", Font.BOLD, 18));
        textPan.setBounds(350,390,320,30);
        add(textPan);

        JLabel l9 = new JLabel("Aadhar Number : ");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(100,440,180,30);
        add(l9);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Raleway", Font.BOLD, 18));
        textAadhar.setBounds(350,440,320,30);
        add(textAadhar);

        JLabel l10 = new JLabel("Senior Citizen : ");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(100,490,180,30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(new Color(252,208,76));
        r1.setBounds(350,490,100,30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(new Color(252,208,76));
        r2.setBounds(460,490,100,30);
        add(r2);

        ButtonGroup SeniorCitizenGroup = new ButtonGroup();
        SeniorCitizenGroup.add(r1);
        SeniorCitizenGroup.add(r2);


        JLabel l11 = new JLabel("Existing Account : ");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(100,520,180,30);
        add(l11);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway", Font.BOLD, 14));
        e1.setBackground(new Color(252,208,76));
        e1.setBounds(350,520,100,30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway", Font.BOLD, 14));
        e2.setBackground(new Color(252,208,76));
        e2.setBounds(460,520,100,30);
        add(e2);

        ButtonGroup existingAccountGroup = new ButtonGroup();
        existingAccountGroup.add(e1);
        existingAccountGroup.add(e2);
  
        JLabel l12 = new JLabel("Form No : ");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(650,10,100,30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 18));
        l13.setBounds(760,10,60,30);
        add(l13);
      
        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(600,580,100,30);
        next.addActionListener(this);
        add(next);     


        setLayout(null);
            setSize(850,750);
            setLocationRelativeTo(null);
            getContentPane().setBackground(new Color(252,208,76));
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

         String rel = (String) combBox.getSelectedItem();
         String cat =(String) combBox2.getSelectedItem();
         String inc = (String) combBox3.getSelectedItem();
         String edu = (String) combBox4.getSelectedItem();
         String occ =(String) combBox5.getSelectedItem();


         String pan = textPan.getText();
         String addhar = textAadhar.getText();

         String scitizen = null;
         if(r1.isSelected()){
            scitizen="Yes";
         }else if(r2.isSelected()){
            scitizen="No";
         }

         String eAccount = null;
         if(e1.isSelected()){
            eAccount="Yes";
         }else if(e2.isSelected()){
            eAccount="No";
         }

         try{
            if(textPan.getText().equals("") || textAadhar.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            }else{

               // System.out.println("Next button clicked. Going to Signup3..");
                cons c1 = new cons();
                String q = "insert into  Signuptwo values('"+formno+"','"+rel+"','"+cat+"','"+inc+"','"+edu+"','"+occ+"','"+pan+"','"+addhar+"','"+scitizen+"','"+eAccount+"')";
                c1.statement.executeUpdate(q);
                System.out.println("Redirecting to Signup3...");
                new Signup3(formno);
                setVisible(false);
            }

         }catch(Exception E){
            E.printStackTrace();
         }



        
    }

    public static void main(String[] args) {
        new Signup2(" ");
    }
    
}

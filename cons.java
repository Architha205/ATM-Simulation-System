package bank.management.system;

import java.sql.*;


public class cons {

     Connection connection;
      Statement statement;

    public cons(){
        try{

            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","Architha@20$");
            statement = connection.createStatement();

        }catch(Exception e){
           
            e.printStackTrace();
            
            
        }
    }
  
}

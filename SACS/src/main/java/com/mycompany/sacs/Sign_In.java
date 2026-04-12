package com.mycompany.sacs;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JOptionPane;


public class Sign_In {
    
   //enetering names and pins for the sign in  
    public static void main(String[] args){
  ArrayList<String> usernames = new ArrayList<>();
  ArrayList<String> pins = new ArrayList<>();
  
  //admin which is able to edit
  usernames.add("admin"); pins.add("1234");
  //workers 
   usernames.add("Liam"); pins.add("5678");
   //visitors that is able to view
    usernames.add("visitor"); pins.add("0000");
  
    //Log In
    
   
   //couting the amount of attempts before time out  
    int attempts = 0;
   // boolean for login if the correct username and password is enetered then it will be true 
    boolean login = false;
    
    while (attempts < 3 ){
        String name = JOptionPane.showInputDialog("Enter Username:");
        String PIN = JOptionPane.showInputDialog("Enter PIN:");
       
        
        boolean found = false;
        // for loop going through each character to see if its correct
        for (int i = 0; i<usernames.size(); i++ ){
            if (usernames.get(i).equals(name) && pins.get(i).equals(PIN)){
                found=true;
                login=true;
                JOptionPane.showMessageDialog(null,"Login Successful Welcome, "+name);
                break;
            }
        }
        if (found) break;
        
        attempts++;
        JOptionPane.showMessageDialog(null,"Incorrect inputs. Attempts left: "+ (3-attempts));
       
    }
    if (!login){
        JOptionPane.showMessageDialog(null,"Timed out - Too many failed attempts.");
        
        //time out feature
         JOptionPane.showMessageDialog(null,"Please wait 3 minutes before trying again");
        
        Timer time = new Timer();
        time.schedule(new TimerTask() {      //opens the timer task
            @Override
            public void run() {             //opens run
                JOptionPane.showMessageDialog(null,"You may try again now");
                time.cancel(); //stopping the timer
            }                   //closes run
        },3*60*1000);            //close timer task
        
    }
    
    }
}

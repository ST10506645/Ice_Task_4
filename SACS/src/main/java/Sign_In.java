import java.util.ArrayList;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;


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
    
    Scanner sc = new Scanner(System.in);
   //couting the amount of attempts before time out  
    int attempts = 0;
   // boolean for login if the correct username and password is enetered then it will be true 
    boolean login = false;
    
    while (attempts < 3 ){
        System.out.print("Enter Username");
        String name = sc.nextLine();
        
         System.out.print("Enter PIN");
        String PIN = sc.nextLine();
        
        boolean found = false;
        // for loop going through each character to see if its correct
        for (int i = 0; i<usernames.size(); i++ ){
            if (usernames.get(i).equals(name) && pins.get(i).equals(PIN)){
                found=true;
                login=true;
                System.out.println("Login Successful! Welcome" + name);
                break;
            }
        }
        if (found) break;
        
        attempts++;
        System.out.println("Incorrect inputs. Attempts left: "+ (3-attempts));
       
    }
    if (!login){
        System.out.println("Timed out - Too many failed attempts.");
        
        //time out feature
        System.out.println("Please wait 3 minutes before trying again");
        
        Timer time = new Timer();
        time.schedule(new TimerTask() {      //opens the timer task
            @Override
            public void run() {             //opens run
                System.out.println("You may try again now");
                time.cancel(); //stopping the timer
            }                   //closes run
        },3*60*1000);            //close timer task
        
    }
    
    }
}

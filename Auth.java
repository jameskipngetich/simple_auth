import java.util.HashMap;   //use hashmap as a dictionary to store credentials
import java.util.Map;
import java.util.Scanner;
import java.util.Arrays;
import java.io.Console;         //to hide passwords
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
public class Auth{
    /*
    A simple program to perform signup and login
    two member methods:
        signup
        login
        */
       Map<String, String> simple_db = new HashMap<>();
       String username;
       String password;
       Scanner Input = new Scanner(System.in);
       Console console = System.console();
       void signup(){
            
            System.out.println("Hallo, Welcome to our Organization\nEnter your details in order to signup\nthank You!");
            System.out.println("Enter Your Username: ");
            username = Input.nextLine();

            
            if ( console == null) {
                //the program is not run on a true command line interface, Then Use GUI
               JPasswordField pf = new JPasswordField();
                int okCxl = JOptionPane.showConfirmDialog(
                    null, 
                    pf, 
                    "Enter Password", 
                    JOptionPane.OK_CANCEL_OPTION, 
                    JOptionPane.QUESTION_MESSAGE
                );

                if (okCxl == JOptionPane.OK_OPTION) {
                    char[] passwordChars = pf.getPassword();
                    String password = new String(passwordChars);
                    
                    // For security, clear the sensitive data from the character array
                    Arrays.fill(passwordChars, ' ');
                }
            }
            else{
                //if the program is run on a true command line interface
                    char[] passwordChars = console.readPassword("Enter Password[Your Input is hidden]: ");        //The input is returned as a char[] (character array) 
                    password = new String(passwordChars);
                    Arrays.fill(passwordChars, ' ');
                
                }
            
            
            simple_db.put(username, password);
            System.out.printf("####################################\n####################################\n##### THANK YOU FOR JOINING US#####\n##### CHANGING THE WORLD#####\n##### PROCEED TO LOGIN#####\n####################################\n####################################\n");
            //System.out.println("The values of the db are: " + simple_db.entrySet()); 
       }

       void login(){
            System.out.println("PLEASE ENTER YOUR CREDENTIALS");
            for(int i = 3; i >= 1; i--){
                System.out.printf("You have %d attempts\n", i);
                System.out.println("Username: ");
                username = Input.nextLine();
                if ( console == null) {
                //the program is not run on a true command line interface, hence cannot hide password
                JPasswordField pf = new JPasswordField();
                int okCxl = JOptionPane.showConfirmDialog(
                    null, 
                    pf, 
                    "Enter Password", 
                    JOptionPane.OK_CANCEL_OPTION, 
                    JOptionPane.QUESTION_MESSAGE
                );

                if (okCxl == JOptionPane.OK_OPTION) {
                    char[] passwordChars = pf.getPassword();
                    String password = new String(passwordChars);
                   
                    // For security, clear the sensitive data from the character array
                    Arrays.fill(passwordChars, ' ');
                }
            }
            else{
                //if the program is run on a true command line interface
                    char[] passwordChars = console.readPassword("Enter Password[Your Input is hidden]: ");        //The input is returned as a char[] (character array) 
                    password = new String(passwordChars);
                    Arrays.fill(passwordChars, ' ');
                
                }
                simple_db.entrySet();
                if (simple_db.containsKey(username)){
                    String correct_pass = simple_db.get(username);
                    if ( password.equals(correct_pass)){
                        System.out.println("Correct!! Acccess Granted");
            
                    }else{
                        System.out.println("Incorrect!! Invalid Credentials");
                    }
                }else{
                        System.out.println("Incorrect!! Invalid* Credentials");
                    }

            }

       }

       public static void main(String[] args){
            
            Auth trial = new Auth();
            
            trial.signup();
            
            trial.login();
            System.out.println("$$$$$$$$$  GRACIAS $$$$$$$$");
       }
    
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package prog5121.poeregisterationandloginfeature;
/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.Random;
public class POERegisterationANDLoginFeature {
    
    //Declare variables using static so they can be accessible to all methods
    static boolean isRunning = true;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Create an object of UserValidation to access its methods
        LogInClass user = new LogInClass();
        int choice;

        while (isRunning) {
            System.out.println("\nWelcome, what would you like to do: \n");
            System.out.println("1. Register");
            System.out.println("2. Login");

            System.out.print("Please enter your choice(1-2): ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                // Keeps looping until a valid username is entered
                while (isRunning) {
                    System.out.print("\nCreate your username: ");
                    String username = scanner.nextLine();
                    if (user.checkUserName(username)) {
                        user.saveUsername = username;
                        break;
                    }
                }

                // Only reaches here once username is valid, keeps looping until valid password
                while (isRunning) {
                    System.out.print("\nCreate your password: ");
                    String password = scanner.nextLine();
                    if (user.checkPasswordComplexity(password)) {
                        user.savePassword = password;
                        break;
                    }
                }

                // Only reaches here once password is valid, keeps looping until valid number
                while (isRunning) {
                    System.out.print("\nEnter your cell phone number: +");
                    String cellNumber = scanner.nextLine();
                    if (user.checkCellPhoneNumber(cellNumber)) {
                        user.phoneNumber = cellNumber;
                        break;
                    }
                }   
                while (isRunning) {
                    System.out.print("\nEnter your first name: ");
                    user.userFirstName = scanner.nextLine();
                    break;
                }
                while (isRunning) {
                    System.out.print("\nEnter your last name: ");
                    user.userLastName = scanner.nextLine();
                    break;
                }
    

                System.out.println("\nRegistration was successful.");
                break;

            case 2:
                // Keeps looping until correct username and password are entered
                while (isRunning) {
                    System.out.print("Enter username: ");
                    String loginUsername = scanner.nextLine();

                    System.out.print("Enter your password: ");
                    String loginPassword = scanner.nextLine();

                    if (user.loginUser(loginUsername, loginPassword)) {
            
                        System.out.println("\nWelcome to QuickChat.");
            
                        System.out.print("How many messages do you want to send: ");
                        int sendMessages = scanner.nextInt();
                        scanner.nextLine();
            
                        int countMessage = 0;
            
                        //Display QuickChat menu
                        Boolean chatRunning = true;
                        while(chatRunning){
                            System.out.println("\nOption 1) Send Messages");
                            System.out.println("Option 2) Show recently sent messages");
                            System.out.println("Option 3) Stored Messages");
                            System.out.println("option 4) Quit");
                            System.out.print("Choose an option: ");
                            String menuChoice = scanner.nextLine().trim();
                
                            switch(menuChoice){
                                case "1":
                                    //Check if the user has reached the number of messages they wanted to send
                                    if(countMessage >= sendMessages){
                                        System.out.println("\nYou have reached your message limit.");
                                        break;
                                    }
                                    while(countMessage < sendMessages){
                                        System.out.println("\n Message " + (countMessage + 1) + " of " + sendMessages);
                            
                            
                                        //Generate Message ID
                                        Random random = new Random();
                                        StringBuilder id = new StringBuilder();
                                        for(int i = 0; i < 10; i++){
                                            id.append(random.nextInt(10));
                                        }
                                        String messageId = id.toString();
                            
                                        //Get and Validate recipient
                                        String recipient = "";
                                        while(true){
                                            System.out.print("Enter recipient cell number: +");
                                            recipient = scanner.nextLine().trim();
                                            MesageClass tempMsg = new MesageClass(messageId, countMessage, recipient, "temp");
                                            String cellCheck = tempMsg.checkRecipientCell(recipient);
                                            if(cellCheck.equals("Cell phone number was successfully captured")){
                                                System.out.println(cellCheck);
                                                break;
                                            }
                                            else{
                                                System.out.println(cellCheck);
                                                break;
                                            }
                                        }
                            
                                        //Get and validate message text
                                        String messageText = "";
                                        while(true){
                                            System.out.print("Type your message (max 250 characters): ");
                                            messageText = scanner.nextLine().trim();
                                            if(messageText.length() > 250){
                                                System.out.println("Please enter a message of less than 250 characters.");
                                    
                                            }
                                            else{
                                                System.out.println("Message sent");
                                                break;
                                            }
                                        }
                            
                                        //Create the message object
                                        MesageClass msg = new MesageClass(messageId, countMessage, recipient, messageText);
                            
                                        System.out.println("\n What would you like to do with this message?");
                                        System.out.println("1) Send Message");
                                        System.out.println("2) Disregard Message");
                                        System.out.println("3) Store Message to send later");
                                        System.out.print("Enter choice: ");
                                        int sendChoice = scanner.nextInt();
                                        scanner.nextLine();
                            
                                        String result = msg.sentMessage(sendChoice);
                                        System.out.println(result);
                            
                                        //Call sentMessage() from MesageClass
                                        if(sendChoice == 1){
                                            System.out.println("\nMessage Details\n");
                                            System.out.println("Message ID: " + msg.getMessageID());
                                            System.out.println("Message Hash: " + msg.getMessageHash());
                                            System.out.println("Recipient: " + msg.getRecipient());
                                            System.out.println("Message: " + msg.getMessageText());
                                        }
                            
                                        countMessage++;
                                    }
                        
                                    //Show total and all sent messages after limit is reached
                        
                                    System.out.println("\n Total messages sent: " + MesageClass.returnTotalMessages());
                                    System.out.println(MesageClass.printMessages());
                                    break;
                        
                        
                                case "2":
                                    System.out.println(MesageClass.printMessages());
                                    break;
                        
                                case "3":
                                    MesageClass.handleMessages(scanner, user.userFirstName + " " + user.userLastName);
                                    break;
                                
                                case "4": 
                                    chatRunning = false;
                                    break;
                            }
                        }
 
                        break;
                    }
                }
                default:
                System.out.println("Invalid option. Please try again.");
                break;
            }
        }

        scanner.close();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121.poeregisterationandloginfeature;

/**
 *
 * @author User
 */
import java.util.ArrayList;
import java.util.Scanner;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;

public class MesageClass {
    //Declarations
    
    String messageId;
    int numMessage;
    String recipient;
    String messageText;
    String messageHash;
    
    //To keep track of all sent messages and tota counts
    public static ArrayList<MesageClass> sentMessages = new ArrayList<>();
    public static int totalMessages = 0;
    public static ArrayList<MesageClass> disregardedMessages = new ArrayList<>();
    public static ArrayList<MesageClass> storedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();
    
    //Constructor
    public MesageClass(String id, int msgNumber, String cell, String text){
        messageId = id;
        numMessage = msgNumber;
        recipient = cell;
        messageText = text;
        messageHash = createMessageHash();
        
    }
    
    
    //Method to check method  message ID is no more than 10 characters
    public Boolean checkMessageID(String messageID){
        if(messageID.length() <= 10){
            return true;
        }
        else{
            return false;
        }
    }
    
    //Method to check the recipient cell phone number
    public String checkRecipientCell(String cellNumber){
        if (cellNumber.startsWith("27") && cellNumber.matches("\\d{11}")){
            return "Cell phone number was successfully captured.";
        }
        else{
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    //Method for creating method hash
    public String createMessageHash(){
        //For getting the first two digits
        String firstDigits = messageId.substring(0, 2);
        
        //For getting first and last word of the message
        String[] words = messageText.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        //Building the hash using String Builder
        StringBuilder hash = new StringBuilder();
        hash.append(firstDigits);
        hash.append(":");
        hash.append(numMessage);
        hash.append(":");
        hash.append(firstWord);
        hash.append(lastWord);
        
        //Return hash in all caps
        return hash.toString().toUpperCase();
    }
    
    //Method for letting the user choose if they want to send, store, or disregard message
    public String sentMessage(int choice){
        
        //Check message length if it is less than 250 characters
        if(messageText.length() > 250){
            int exceeds = messageText.length() - 250;
            return "Message exceeds 250 characters by " + exceeds + " ; Please reduce the size." ;
        }
        
        if(choice == 1){
            MesageClass newMessage = new MesageClass(messageId, numMessage, recipient, messageText);
            sentMessages.add(newMessage);
            totalMessages++;
            messageHashes.add(this.messageHash);
            messageIDs.add(this.messageId);
            return "Message successfully sent.";
            
        }
        else if(choice == 2){
            disregardedMessages.add(this);
            return "Message disregarded.";
            
        }
        else if(choice == 3){
            storedMessages.add(this);
            messageHashes.add(this.messageHash);
            messageIDs.add(this.messageId);
            storeMessage();
            return "Message successfully stored.";
            
        }
        else{
            return null;
        }
        
    }
    
    //Method for printing all sent messages
    public static String printMessages(){
        StringBuilder allMessages = new StringBuilder();
        
        for(MesageClass msg : sentMessages){
            allMessages.append("\n Message\n");
            allMessages.append("MessageID: ").append(msg.getMessageID()).append("\n");
            allMessages.append("Message Hash: ").append(msg.getMessageHash()).append("\n");
            allMessages.append("Recipient: ").append(msg.getRecipient()).append("\n");
            allMessages.append("Message: ").append(msg.getMessageText()).append("\n");
        }
        
        return allMessages.toString();
    }
    
    //Method for returning the total number of messages
    public static int returnTotalMessages(){
        return totalMessages;
    }
    
    //Method for storing message in JSON
    public void storeMessage(){
        
        JSONObject obj = new JSONObject();
        obj.put("messageID", messageId);
        obj.put("numMessage", numMessage);
        obj.put("recipient", recipient);
        obj.put("messageText", messageText);
        obj.put("messageHash", messageHash);
        
        
        JSONArray array = new JSONArray();
        
        //Read exisiting file so it doesn't overwrite previous messages
        java.io.File file = new java.io.File("messages.json");
        if(file.exists()){
            try{
                JSONParser parser = new JSONParser();
                array = (JSONArray) parser.parse(new java.io.FileReader(file));
                
            }catch(Exception e){
                System.out.println("Error reading file: " + e.getMessage());
            }
        }
        
        //Add new message to array
        array.add(obj);
        
        //Write back the file
        try{
            java.io.FileWriter fileWriter = new java.io.FileWriter("message.json");
            fileWriter.write(array.toJSONString());
            fileWriter.close();
        }catch(Exception e){
            System.out.println("Error saving messages: " + e.getMessage());
        }
        
        
    }
    
    public String checkMessageLength(String message){
        if(message.length() <= 250){
            return "Message ready to send.";
            
        }
        else{
            int exceeds = message.length() - 250;
            return "Message exceeds 250 characters by " + exceeds + "; Please reduce the size.";
        }
    }
    
    public static void handleMessages(Scanner scanner, String senderName){
        
        // Load from JSON file first
        loadStoredMessages();
    
        System.out.println("\n Stored Messages");
        System.out.println("a) Sender and recipient of all stored messages");
        System.out.println("b) Longest stored message");
        System.out.println("c) Search by message ID");
        System.out.println("d) Search by recipient");
        System.out.println("e) Delete message by hash");
        System.out.println("f) Full report");
        System.out.print("Choose: ");
        String storedChoice = scanner.nextLine().trim().toLowerCase();
    
        switch(storedChoice){
        
            case "a":
                if(storedMessages.isEmpty()){
                    System.out.println("No stored messages found.");
                    break;
                }
                for(MesageClass msg : storedMessages){
                    System.out.println("Sender: " + senderName + " | Recipient: +" + msg.getRecipient());
                }
                break;
        
            case "b":
                if(storedMessages.isEmpty()){
                    System.out.println("No stored messages found.");
                    break;
                }
                MesageClass longest = storedMessages.get(0);
                for(MesageClass msg : storedMessages){
                    if(msg.getMessageText().length() > longest.getMessageText().length()){
                        longest = msg;
                    }
                }
                System.out.println("Longest message: " + longest.getMessageText());
                break;
        
            case "c":
                System.out.print("Enter message ID: ");
                String searchID = scanner.nextLine().trim();
                boolean foundID = false;
                for(MesageClass msg : storedMessages){
                    if(msg.getMessageID().equals(searchID)){
                        System.out.println("Recipient: +" + msg.getRecipient());
                        System.out.println("Message: " + msg.getMessageText());
                        foundID = true;
                        break;
                    }
                }
                if(!foundID) System.out.println("No message found with that ID.");
                break;
        
            case "d":
                System.out.print("Enter recipient number (without +): ");
                String searchRec = scanner.nextLine().trim();
                boolean foundRec = false;
                for(MesageClass msg : storedMessages){
                    if(msg.getRecipient().equals(searchRec)){
                        System.out.println("Message: " + msg.getMessageText());
                        foundRec = true;
                    }
                }
                if(!foundRec) System.out.println("No messages found for that recipient.");
                break;
        
            case "e":
                System.out.print("Enter message hash: ");
                String hash = scanner.nextLine().trim();
                boolean removed = storedMessages.removeIf(msg -> msg.getMessageHash().equals(hash));
                if(removed) System.out.println("Message successfully deleted.");
                else System.out.println("No message found with that hash.");
                break;
        
            case "f":
                if(storedMessages.isEmpty()){
                    System.out.println("No stored messages found.");
                    break;
                }
                for(MesageClass msg : storedMessages){
                    System.out.println("\n Messages");
                    System.out.println("Message ID:   " + msg.getMessageID());
                    System.out.println("Message Hash: " + msg.getMessageHash());
                    System.out.println("Recipient: +" + msg.getRecipient());
                    System.out.println("Message: " + msg.getMessageText());
                }
                break;
        
            default:
               System.out.println("Invalid option.");
        }
    }
    
    public static void loadStoredMessages(){
        java.io.File file = new java.io.File("messages.json");
        
        if(!file.exists()){
            System.out.println("No stored messages file found.");
            return;
        }
        
        try{
            JSONParser parser = new JSONParser();
            JSONArray array = (JSONArray) parser.parse(new java.io.FileReader(file));
            storedMessages.clear();
            
            for(Object obj : array){
                JSONObject json = (JSONObject) obj;
                String id   = (String) json.get("messageID");
                int    num  = ((Long) json.get("numMessage")).intValue();
                String rec  = (String) json.get("recipient");
                String text = (String) json.get("messageText");
                storedMessages.add(new MesageClass(id, num, rec, text));
            }
            
             System.out.println("Stored messages loaded successfully.");
             
        }
        catch(Exception e){
            System.out.println("Error loading stored messages: " + e.getMessage());
        }
    }
      
    
    //Getters
    public String getMessageID(){
        return messageId;
    }
    
    public int getMessageNumber(){
        return numMessage;
    }
    
    public String getRecipient(){
        return recipient;
    }
    
    public String getMessageText(){
        return messageText;
    }
    
    public String getMessageHash(){
        return messageHash;
    }
}

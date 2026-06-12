/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestLoginAndRegisteration;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import prog5121.poeregisterationandloginfeature.MesageClass;

/**
 *
 * @author User
 */
public class Part3TEST {
    
    MesageClass message1, message2, message3, message4, message5;
    
    @BeforeEach
    public void setUp(){
        MesageClass.sentMessages = new ArrayList<>();
        MesageClass.storedMessages = new ArrayList<>();
        MesageClass.disregardedMessages = new ArrayList<>();
        
        message1 = new MesageClass("0909090909", 0, "27834557896", "Did you get the cake?");
        message2 = new MesageClass("0606060606", 1, "27838884567", "Where are you? You are late! I have asked you to be on time.");
        message3 = new MesageClass("0808080808", 2, "27834484567", "Yohoooo, I am at your gate.");
        message4 = new MesageClass("0838884567", 3, "0838884567", "It is dinner time!");
        message5 = new MesageClass("0908070609", 4, "27838884567", "Ok, I am leaving without you.");

        MesageClass.sentMessages.add(message1);
        MesageClass.storedMessages.add(message2);
        MesageClass.disregardedMessages.add(message3);
        MesageClass.sentMessages.add(message4);
        MesageClass.storedMessages.add(message5);
        
    }
    
    @Test
    public void testSentMessages1() {
       assertEquals("Did you get the cake?", MesageClass.sentMessages.get(0).getMessageText()); 
    }
    
    
    @Test
    public void testSentMessages2() {
        assertEquals("It is dinner time!", MesageClass.sentMessages.get(1).getMessageText());
    }
    
    @Test
    public void testDisplayLongestMessage(){
        MesageClass longest = MesageClass.storedMessages.get(0);
        for (MesageClass msg : MesageClass.storedMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest.getMessageText());
    }
    
    @Test
    public void testSearchMessageId(){
        String result = "";
        for (MesageClass msg : MesageClass.sentMessages) {
            if (msg.getMessageID().equals("0838884567")) {
                result = msg.getMessageText();
            }
        }
        assertEquals("It is dinner time!", result);
    }
    
    @Test
    public void testSearchRecipient(){
        String result = "";
        for (MesageClass msg : MesageClass.storedMessages) {
            if (msg.getRecipient().equals("27838884567")) {
                result = result + msg.getMessageText() + " ";
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time. Ok, I am leaving without you. ", result);
    }
    
    @Test
    public void testDeleteMessageByHash(){
        String hashToDelete = message2.getMessageHash();
        MesageClass.storedMessages.removeIf(msg -> msg.getMessageHash().equals(hashToDelete));
        assertEquals(1, MesageClass.storedMessages.size());
    }
    
    @Test
    public void testDisplayReport(){
        assertEquals("27838884567", MesageClass.storedMessages.get(0).getRecipient());
        assertEquals("Where are you? You are late! I have asked you to be on time.", MesageClass.storedMessages.get(0).getMessageText());
        assertEquals(message2.getMessageHash(), MesageClass.storedMessages.get(0).getMessageHash());
    }
   
}

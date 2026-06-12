/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestLoginAndRegisteration;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import prog5121.poeregisterationandloginfeature.MesageClass;

/**
 *
 * @author User
 */
public class MessageTest2 {
    
    private String generateMessageId(){
        Random random = new Random();
        StringBuilder id = new StringBuilder();
        for(int i = 0; i < 10; i++){
            id.append(random.nextInt(10));
        }
        return id.toString();
    }
    
    @Test
    public void testMessageLength_Success() {
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", msg.checkMessageLength("Hi Mike, can you please join us for dinner tonight?"));
        
    }
    
    @Test
    public void testMessageLength_Failure(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        String longMessage = "A".repeat(260);
        assertEquals("Message exceeds 250 characters by 10; Please reduce the size.", msg.checkMessageLength(longMessage));
        
    }
    
    @Test
    public void testRecipient_Success(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number was successfully captured.", msg.checkRecipientCell("27718693002"));   
    }
    
    @Test
    public void testRecipient_Failure(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell("08575975889"));
    }
    
    @Test
    public void testMessageHash_Correct(){
        MesageClass msg = new MesageClass("0011768363", 0, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("00:0:HITONIGHT?", msg.getMessageHash());
    }
    
    @Test
    public void testsentMessage_Send(){
        MesageClass.sentMessages.clear();
        MesageClass.totalMessages = 0;
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }
    
    @Test
    public void testSentMessage_Disregard(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message disregarded.", msg.sentMessage(0));
        
    }
    
    @Test
    public void testSentMessage_Store(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully stored.", msg.sentMessage(2));
    }

    
}

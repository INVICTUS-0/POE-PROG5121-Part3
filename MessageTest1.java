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
public class MessageTest1 {
    
    private String generateMessageId(){
        Random random = new Random();
        StringBuilder id = new StringBuilder();
        for(int i = 0; i < 10; i++){
            id.append(random.nextInt(10));
        }
        return id.toString();
    }
    
    //TEST 1 FOR TASK 1
    @Test
    public void testTask1_RecipientValid() {
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number was successfully captured.", msg.checkRecipientCell("27718693002"));
    }
    
    @Test
    public void testTask1_MessageHashGenerated(){
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageHash());
    }
    
    @Test
    public void testTask1_sendMessage(){
        MesageClass.sentMessages.clear();
        MesageClass.totalMessages = 0;
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }
    
    @Test
    public void testTask1_TotalSentMessages(){
        MesageClass.sentMessages.clear();
        MesageClass.totalMessages = 0;
        MesageClass msg = new MesageClass(generateMessageId(), 1, "27718693002", "Hi Mike, can you join us for dinner tonight?");
        msg.sentMessage(1);
        assertEquals(1, MesageClass.returnTotalMessages());
    }
    
    //TEST 2 FOR TASK 2
    
    @Test
    public void testTask2_InvalidRecipient(){
        MesageClass msg = new MesageClass(generateMessageId(), 2, "08575975889", "Hi Keegan, did you recieve the payment?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell("08575975889"));
    }
    
    @Test
    public void testTask2_MessageHashGenerated(){
        MesageClass msg = new MesageClass(generateMessageId(), 2, "08575975889", "Hi Keegan, did you recieve the payment?");
        assertNotNull(msg.getMessageHash());
    }
    
    @Test
    public void testTask2_DiscardMessage(){
        MesageClass msg = new MesageClass(generateMessageId(), 2, "08575975889", "Hi Keegan, did you recieve the payment?");
        assertEquals("Message disregarded.", msg.sentMessage(0));
    }
    
    @Test
    public void testTask2_TotalMessagesAfterDiscard(){
        MesageClass.sentMessages.clear();
        MesageClass.totalMessages = 0;
        MesageClass msg = new MesageClass(generateMessageId(), 2, "08575975889", "Hi Keegan, did you get the payment?");
        msg.sentMessage(0);
        assertEquals(0, MesageClass.returnTotalMessages());
        
    }
        
}

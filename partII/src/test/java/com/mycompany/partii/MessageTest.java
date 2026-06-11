/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.partii;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 *
 * @author user
 */
public class MessageTest {
    
    // Tracks console output to verify display reports and search functions
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        // Redirect system prints to our tracker stream
        System.setOut(new PrintStream(outputStreamCaptor));

        // Reset your main application arrays and counters to clean states
        Message.totalMessages = 0;
        Message.disregardedCount = 0;
        Message.storedCount = 0;
        
        for (int i = 0; i < 100; i++) {
            Message.messages[i] = null;
            Message.sentMessages[i] = null;
            Message.disregardedMessages[i] = null;
            Message.storedMessages[i] = null;
            Message.messageHashes[i] = null;
            Message.messageIDs[i] = null;
            Message.recipients[i] = null;
        }
    }
    
    @AfterEach
    public void tearDown() {
        // Restore standard output printing
        System.setOut(originalOut);
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        assertTrue(Message.checkMessageID("1234567890"));
        assertFalse(Message.checkMessageID("12345678901")); // Fails if over 10 chars
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        assertEquals("Contact successfully captured.", Message.checkRecipientCell("+27821234567"));
        assertEquals("Contact number is incorrectly formatted!!", Message.checkRecipientCell("0821234567"));
    }

    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String result = Message.createMessageHash("1234567890", "Hello world program", 0);
        assertEquals("12:0:HELLOPROGRAM", result);
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        assertEquals(0, Message.returnTotalMessages());
        Message.totalMessages = 5;
        assertEquals(5, Message.returnTotalMessages());
    }

    /**
     * Backend Test for Option 4 choice 1: Display Stored Messages
     */
    @Test
    public void testDisplayStoredMessages() {
        // Seed mock stored data into arrays
        Message.storedMessages[0] = "Welcome home";
        Message.recipients[0] = "+27821111111";
        Message.storedCount = 1;

        Message.displayStoredMessages();
        
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Recipient: +27821111111"));
        assertTrue(output.contains("Message: Welcome home"));
    }

    /**
     * Backend Test for Option 4 choice 2: Display Longest Stored Message
     */
    @Test
    public void testDisplayLongestMessage() {
        Message.storedMessages[0] = "Tiny";
        Message.storedMessages[1] = "This is definitely the longest string here";
        Message.storedMessages[2] = "Medium String";
        Message.storedCount = 3;

        Message.displayLongestMessage();
        
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Longest Message: This is definitely the longest string here"));
    }

    /**
     * Backend Test for Option 4 choice 3: Search Message ID
     */
    @Test
    public void testSearchByMessageID() {
        Message.messageIDs[0] = "ID-99";
        Message.storedMessages[0] = "Found through ID";
        Message.recipients[0] = "+27822222222";
        Message.storedCount = 1;

        // Search for existing ID
        Message.searchByMessageID("ID-99");
        assertTrue(outputStreamCaptor.toString().contains("Message: Found through ID"));
        
        // Search for fake ID
        Message.searchByMessageID("FAKE-ID");
        assertTrue(outputStreamCaptor.toString().contains("Message ID not found."));
    }

    /**
     * Backend Test for Option 4 choice 4: Search Recipient
     */
    @Test
    public void testSearchByRecipient() {
        Message.recipients[0] = "+27833333333";
        Message.storedMessages[0] = "Specific User Message";
        Message.storedCount = 1;

        Message.searchByRecipient("+27833333333");
        assertTrue(outputStreamCaptor.toString().contains("Specific User Message"));
    }

    /**
     * Backend Test for Option 4 choice 5: Delete Message Using Hash
     */
    @Test
    public void testDeleteByHash() {
        Message.messageHashes[0] = "12:1:FIRSTLAST";
        Message.storedMessages[0] = "Message to drop";
        
        Message.messageHashes[1] = "55:2:KEEPME";
        Message.storedMessages[1] = "Message to save";
        
        Message.storedCount = 2;

        // Execute target delete method
        Message.deleteByHash("12:1:FIRSTLAST");

        // Assert count decreased and the array elements properly shifted left down to index 0
        assertEquals(1, Message.storedCount);
        assertEquals("Message to save", Message.storedMessages[0]);
        assertEquals("55:2:KEEPME", Message.messageHashes[0]);
    }

    /**
     * Backend Test for Option 4 choice 6: Full Report
     */
    @Test
    public void testDisplayReport() {
        Message.messageIDs[0] = "REP-01";
        Message.messageHashes[0] = "HASH-XYZ";
        Message.recipients[0] = "+27844444444";
        Message.storedMessages[0] = "Report details text";
        Message.storedCount = 1;

        Message.displayReport();
        
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Message ID: REP-01"));
        assertTrue(output.contains("Hash: HASH-XYZ"));
        assertTrue(output.contains("Recipient: +27844444444"));
        assertTrue(output.contains("Message: Report details text"));
    }
}

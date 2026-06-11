/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.partii;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class Message {
    public static boolean checkMessageID(String messageID) {
    // Checks if messageID length is less than or equal to 10
    return messageID != null && messageID.length() <= 10;
    }
    public static String checkRecipientCell(String rCell) {
    // Checks if the number starts with +27 and length is <=12
    if (rCell.startsWith("+27") && rCell.length() <= 12) {
        return "Contact successfully captured.";
    } else {
        return "Contact number is incorrectly formatted!!";
    }
    }
    public static String createMessageHash(String messageID, String message, int messageNumber) {

    String[] words = message.split(" ");

    String firstWord = words[0].toUpperCase();
    String lastWord = words[words.length - 1].toUpperCase();

    return messageID.substring(0, 2)
            + ":" + messageNumber
            + ":" + firstWord + lastWord;
}
static String[] messages = new String[100];
static int totalMessages = 0;

static String[] sentMessages = new String[100];
static String[] disregardedMessages = new String[100];
static String[] storedMessages = new String[100];
static String[] messageHashes = new String[100];
static String[] messageIDs = new String[100];
static String[] recipients = new String[100];

static int disregardedCount = 0;
static int storedCount = 0;

public static int returnTotalMessages(){
    return totalMessages;
}
public static void displayStoredMessages() {

    for(int i = 0; i < storedCount; i++) {

        System.out.println("Recipient: " + recipients[i]);
        System.out.println("Message: " + storedMessages[i]);
    }
}
public static void displayLongestMessage() {

    if(storedCount == 0) {
        System.out.println("No stored messages.");
        return;
    }

    String longest = storedMessages[0];

    for(int i = 1; i < storedCount; i++) {

        if(storedMessages[i].length() > longest.length()) {
            longest = storedMessages[i];
        }
    }

    System.out.println("Longest Message: " + longest);
}
public static void searchByMessageID(String id) {

    for(int i = 0; i < storedCount; i++) {

        if(messageIDs[i].equals(id)) {

            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Message: " + storedMessages[i]);
            return;
        }
    }

    System.out.println("Message ID not found.");
}
public static void searchByRecipient(String recipient) {

    boolean found = false;

    for(int i = 0; i < storedCount; i++) {

        if(recipients[i].equals(recipient)) {

            System.out.println(storedMessages[i]);
            found = true;
        }
    }

    if(!found) {
        System.out.println("No messages found.");
    }
}
public static void deleteByHash(String hash) {

    for(int i = 0; i < storedCount; i++) {

        if(messageHashes[i].equals(hash)) {

            for(int j = i; j < storedCount - 1; j++) {

                storedMessages[j] = storedMessages[j + 1];
                recipients[j] = recipients[j + 1];
                messageIDs[j] = messageIDs[j + 1];
                messageHashes[j] = messageHashes[j + 1];
            }

            storedCount--;

            System.out.println("Message deleted.");
            return;
        }
    }

    System.out.println("Hash not found.");
}
public static void displayReport() {

    for(int i = 0; i < storedCount; i++) {

        System.out.println("Message ID: " + messageIDs[i]);
        System.out.println("Hash: " + messageHashes[i]);
        System.out.println("Recipient: " + recipients[i]);
        System.out.println("Message: " + storedMessages[i]);
        System.out.println("-------------------");
    }
}

      
    

    
    public static void main(String[] args)

     {
        Scanner scanner=new Scanner(System.in);
        
         boolean running = true;
        
      while(running){
      System.out.println("CHOOSE ONE OPTION TO PROCEED!!! ");
      System.out.println("(1)ENTER MESSAGE ");
      System.out.println("(2)CHECK RECENT MESSAGE ");
      System.out.println("(3)EXIT THE PROGRAM ");
      System.out.println("(4)STORED MESSAGES ");
      
      int num= scanner.nextInt();
      String message;
      message= scanner.next();
      
      if(message.length() > 250){
    System.out.println("Please enter a message of less than 250 characters");
    continue;
}
      
      if(num == 1){

    scanner.nextLine();

     String messageID = String.format("%010d",
        (long)(Math.random() * 10000000000L));

System.out.println("GENERATED MESSAGE ID: " + messageID);
      

    System.out.println("ENTER RECIPIENT NUMBER:");
    String recipient = scanner.nextLine();

    System.out.println(checkRecipientCell(recipient));

    System.out.println("TYPE MESSAGE:");
    message = scanner.nextLine();

    if(message.length() > 250){
    System.out.println("Please enter a message of less than 250 characters");
    continue;
}

System.out.println("Choose option:");
System.out.println("1. Send Message");
System.out.println("2. Disregard Message");
System.out.println("3. Store Message");

int option = scanner.nextInt();
scanner.nextLine();

if(option == 1){

    String hash = createMessageHash(
            messageID,
            message,
            totalMessages);
          sentMessages[totalMessages] = message;
          messageHashes[totalMessages] = hash;
          messageIDs[totalMessages] = messageID;
          recipients[totalMessages] = recipient;

    messages[totalMessages] = message;
    totalMessages++;

    System.out.println("MESSAGE HASH: " + hash);
    System.out.println("Message successfully sent");
     System.out.println("TOTAL MESSAGES SENT: "+ returnTotalMessages());

}
else if(option == 2){

    disregardedMessages[disregardedCount] = message;
disregardedCount++;

System.out.println("Press 0 to delete the message");

}
else if(option == 3){

    storedMessages[storedCount] = message;
messageIDs[storedCount] = messageID;
messageHashes[storedCount] = createMessageHash(
        messageID,
        message,
        storedCount + 1);
recipients[storedCount] = recipient;

storedCount++;

System.out.println("Message successfully stored");

}
else{

    System.out.println("Invalid option");

}
      
                                    
           
      } else{
          if(num==2){

               System.out.println("COMING SOON!!");

          }else{

              if(num==3){

                System.out.println("THANK YOU FOR USING HABIB SYSTEM AND GOODBYE");
                break;

             }else{
            //PART 3
                 if(num==4){

                    System.out.println("===== STORED MESSAGES =====");
                    System.out.println("1. Display Stored Messages");
                    System.out.println("2. Display Longest Stored Message");
                    System.out.println("3. Search Message ID");
                    System.out.println("4. Search Recipient");
                    System.out.println("5. Delete Message Using Hash");
                    System.out.println("6. Full Report");
                    System.out.println("7. Back");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if(choice==1){

                    displayStoredMessages();

                }else{

                    if(choice==2){

                        displayLongestMessage();

                    }else{

                        if(choice==3){

                            System.out.println("Enter Message ID:");
                            String id = scanner.nextLine();

                            searchByMessageID(id);

                        }else{

                            if(choice==4){

                                System.out.println("Enter Recipient:");
                                String recipient = scanner.nextLine();

                                searchByRecipient(recipient);

                            }else{

                                if(choice==5){

                                    System.out.println("Enter Hash:");
                                    String hash = scanner.nextLine();

                                    deleteByHash(hash);

                                }else{

                                    if(choice==6){

                                        displayReport();

                                    }else{

                                        if(choice==7){

                                            continue;

                                        }else{

                                            System.out.println("Invalid option");

                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
      }
      }
     }
}
      
        
      





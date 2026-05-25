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

public static int returnTotalMessages(){
    return totalMessages;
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

    messages[totalMessages] = message;
    totalMessages++;

    System.out.println("MESSAGE HASH: " + hash);
    System.out.println("Message successfully sent");
     System.out.println("TOTAL MESSAGES SENT: "+ returnTotalMessages());

}
else if(option == 2){

    System.out.println("Press 0 to delete the message");

}
else if(option == 3){

    System.out.println("Message successfully stored");

}
else{

    System.out.println("Invalid option");

}
      
                                    
           
      } else{
          if(num==2){
              System.out.println("COMING SOON!!");
              break;

          }else{
              if(num==3){
                  System.out.println("THANK YOU FOR USING HABIB SYSTEM AND GOODBYE");
                  break;
                  
              }
          }
        }
      
    }
    }  
        


    }
    
        
      





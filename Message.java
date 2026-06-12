import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import org.json.JSONObject;
import org.json.JSONArray;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Message class handles all messaging functionality for QuickChat
 * 
 * REFERENCE:
 * JSON handling using org.json library
 * Source: https://github.com/stleary/JSON-java
 */
public class Message {
    
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String status; 
    
    private static int totalMessagesSent = 0;
    private static ArrayList<Message> allMessages = new ArrayList<Message>();
    private static int nextMessageNumber = 1;
    private static Random random = new Random();
    
    public Message(String recipient, String messageText) {
        this.messageID = generateMessageID();
        this.messageNumber = nextMessageNumber++;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash();
        this.status = "created";
    }
    
    
    private String generateMessageID() {
        long id = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }
    
    
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }
    
    
    public String checkRecipientCell() {
        if (recipient == null) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        if (recipient.startsWith("+") && recipient.length() >= 10 && recipient.length() <= 14) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    
    public String checkMessageLength() {
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    
    public String createMessageHash() {
        String idPrefix = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        
        
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0].toUpperCase() : "";
        String lastWord = words.length > 1 ? words[words.length - 1].toUpperCase() : firstWord;
        
        return idPrefix + ":" + messageNumber + ":" + firstWord + lastWord;
    }
    
    
    public String sendMessage(Scanner scanner) {
        System.out.println("\n--- Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message (Delete)");
        System.out.println("3. Store Message (Save for later)");
        System.out.print("Choose option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); 
        
        switch (choice) {
            case 1:
                this.status = "sent";
                totalMessagesSent++;
                allMessages.add(this);
                saveToJsonFile();
                return "Message successfully sent.";
            case 2:
                this.status = "disregarded";
                return "Press 0 to delete the message.";
            case 3:
                this.status = "stored";
                allMessages.add(this);
                saveToJsonFile();
                return "Message successfully stored.";
            default:
                return "Invalid option. Message not processed.";
        }
    }
    
    
    private void saveToJsonFile() {
        try {
            JSONArray jsonArray = new JSONArray();
            
            for (Message msg : allMessages) {
                JSONObject jsonMsg = new JSONObject();
                jsonMsg.put("messageID", msg.messageID);
                jsonMsg.put("messageNumber", msg.messageNumber);
                jsonMsg.put("recipient", msg.recipient);
                jsonMsg.put("messageText", msg.messageText);
                jsonMsg.put("messageHash", msg.messageHash);
                jsonMsg.put("status", msg.status);
                jsonArray.put(jsonMsg);
            }
            
            try (FileWriter file = new FileWriter("messages.json")) {
                file.write(jsonArray.toString(4));
            }
        } catch (IOException e) {
            System.out.println("Error saving to JSON: " + e.getMessage());
        }
    }
    
    
    public static void loadFromJsonFile() {
        try {
            String content = new String(Files.readAllBytes(Paths.get("messages.json")));
            JSONArray jsonArray = new JSONArray(content);
            
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonMsg = jsonArray.getJSONObject(i);
                Message msg = new Message(
                    jsonMsg.getString("recipient"),
                    jsonMsg.getString("messageText")
                );
                msg.messageID = jsonMsg.getString("messageID");
                msg.messageNumber = jsonMsg.getInt("messageNumber");
                msg.messageHash = jsonMsg.getString("messageHash");
                msg.status = jsonMsg.getString("status");
                if (msg.status.equals("sent")) {
                    totalMessagesSent++;
                }
                allMessages.add(msg);
            }
        } catch (IOException e) {
            
        }
    }
    
    
    public String printMessage() {
        return "Message ID: " + messageID + 
               " | Message Hash: " + messageHash + 
               " | Recipient: " + recipient + 
               " | Message: " + messageText;
    }
    
   
    public static String printAllMessages() {
        if (allMessages.isEmpty()) {
            return "No messages to display.";
        }
        
        StringBuilder result = new StringBuilder();
        for (Message msg : allMessages) {
            result.append(msg.printMessage()).append("\n");
        }
        return result.toString();
    }
    
   
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
   
    public String getMessageID() { return messageID; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public String getStatus() { return status; }
}
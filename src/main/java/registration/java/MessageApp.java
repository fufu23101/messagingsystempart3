/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration.java;

import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class MessageApp {

    // ===== REQUIRED PARALLEL ARRAYS =====
    private final String[] senderArray = new String[100];
    private final String[] recipientArray = new String[100];
    private final String[] messageTextArray = new String[100];
    private final String[] messageIDArray = new String[100];
    private final String[] messageHashArray = new String[100];
    private final int[] messageNumberArray = new int[100];

    private int messageCount = 0;

    public void startMessaging() {
        boolean running = true;

        while (running) {
            int choice = getMenuChoice();

            switch (choice) {
                case 1 -> addMessages();
                case 2 -> showMessagingFeatures();
                case 3 -> {
                    saveMessagesToJSON();
                    JOptionPane.showMessageDialog(null, "Exiting QuickChat...");
                    running = false;
                }
            }
        }
    }

    private int getMenuChoice() {
        while (true) {
            String input = JOptionPane.showInputDialog("""
                    === QuickChat Menu ===
                    1) Send Messages
                    2) Message Tools
                    3) Quit
                    Enter option (1-3):""");

            if (input == null) return 3;

            try {
                int c = Integer.parseInt(input);
                if (c >= 1 && c <= 3) return c;
            } catch (Exception e) { }

            JOptionPane.showMessageDialog(null, "Enter valid option (1–3).");
        }
    }

    // ========= PART 3: FULL MESSAGE MENU =========
    private void showMessagingFeatures() {
        String menu = """
                === MESSAGE TOOLS ===
                1) Show Longest Message
                2) Search Messages by Recipient
                3) Delete Message by Hash
                4) Load Messages from JSON File
                5) Display Full Message Report
                6) Back to Main
                """;

        String input = JOptionPane.showInputDialog(menu);
        if (input == null) return;

        switch (input) {
            case "1" -> displayLongestMessage();
            case "2" -> searchByRecipient();
            case "3" -> deleteMessageByHash();
            case "4" -> loadMessagesFromJSON();
            case "5" -> displayMessageReport();
            default -> JOptionPane.showMessageDialog(null, "Invalid option.");
        }
    }

    // ========= PART 3: SEND MESSAGES ==========
    private void addMessages() {
        String r = JOptionPane.showInputDialog("How many messages?");
        if (r == null) return;

        int num = Integer.parseInt(r);

        for (int i = 0; i < num; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient (+27...):");
            String text = JOptionPane.showInputDialog("Enter message (max 250 chars):");

            Message m = new Message(messageCount + 1, recipient, text);

            messageNumberArray[messageCount] = m.getMessageNumber();
            senderArray[messageCount] = m.getSender();
            recipientArray[messageCount] = m.getRecipient();
            messageTextArray[messageCount] = m.getMessageText();
            messageIDArray[messageCount] = m.getMessageID();
            messageHashArray[messageCount] = m.getMessageHash();

            messageCount++;

            JOptionPane.showMessageDialog(null, "Message Sent!\n" + m.printMessage());
        }
    }

    // ========= PART 3: LONGEST MESSAGE ==========
    private void displayLongestMessage() {
        if (messageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages stored.");
            return;
        }

        int index = 0;
        int maxLen = messageTextArray[0].length();

        for (int i = 1; i < messageCount; i++) {
            if (messageTextArray[i].length() > maxLen) {
                maxLen = messageTextArray[i].length();
                index = i;
            }
        }

        JOptionPane.showMessageDialog(null,
                "=== Longest Message ===\n" +
                "Recipient: " + recipientArray[index] + "\n" +
                "Message: " + messageTextArray[index] + "\n" +
                "Length: " + maxLen + " characters");
    }

    // ========= PART 3: SEARCH BY RECIPIENT ==========
    private void searchByRecipient() {
        String rec = JOptionPane.showInputDialog("Enter recipient to search:");
        if (rec == null) return;

        StringBuilder result = new StringBuilder("=== Messages for " + rec + " ===\n");

        boolean found = false;
        for (int i = 0; i < messageCount; i++) {
            if (recipientArray[i].equals(rec)) {
                result.append("Message ").append(messageNumberArray[i]).append(": ")
                        .append(messageTextArray[i]).append("\n");
                found = true;
            }
        }

        if (!found)
            JOptionPane.showMessageDialog(null, "No messages found.");
        else
            JOptionPane.showMessageDialog(null, result.toString());
    }

    // ========= PART 3: DELETE BY HASH ==========
    private void deleteMessageByHash() {
        String hash = JOptionPane.showInputDialog("Enter Message Hash to delete:");
        if (hash == null) return;

        for (int i = 0; i < messageCount; i++) {
            if (messageHashArray[i].equals(hash)) {

                // SHIFT LEFT
                for (int j = i; j < messageCount - 1; j++) {
                    senderArray[j] = senderArray[j + 1];
                    recipientArray[j] = recipientArray[j + 1];
                    messageTextArray[j] = messageTextArray[j + 1];
                    messageIDArray[j] = messageIDArray[j + 1];
                    messageHashArray[j] = messageHashArray[j + 1];
                    messageNumberArray[j] = messageNumberArray[j + 1];
                }

                messageCount--;
                JOptionPane.showMessageDialog(null, "Message deleted successfully.");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Hash not found.");
    }

    // ========= PART 3: READ JSON FILE ==========
    private void loadMessagesFromJSON() {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader("messages.json"));

            messageCount = 0; // reset

            for (Object o : arr) {
                JSONObject obj = (JSONObject) o;

                messageNumberArray[messageCount] = Integer.parseInt(obj.get("MessageNumber").toString());
                messageIDArray[messageCount] = obj.get("MessageID").toString();
                messageHashArray[messageCount] = obj.get("MessageHash").toString();
                recipientArray[messageCount] = obj.get("Recipient").toString();
                messageTextArray[messageCount] = obj.get("Message").toString();
                senderArray[messageCount] = "DEFAULT";

                messageCount++;
            }

            JOptionPane.showMessageDialog(null, "JSON loaded successfully.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error reading JSON: " + e.getMessage());
        }
    }

    // ========= PART 3: MESSAGE REPORT ==========
    private void displayMessageReport() {
        if (messageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages available.");
            return;
        }

        StringBuilder report = new StringBuilder("=== MESSAGE REPORT ===\n\n");

        report.append("Total Messages: ").append(messageCount).append("\n\n");

        for (int i = 0; i < messageCount; i++) {
            report.append("Message ").append(messageNumberArray[i]).append(":\n")
                    .append("Recipient: ").append(recipientArray[i]).append("\n")
                    .append("ID: ").append(messageIDArray[i]).append("\n")
                    .append("Hash: ").append(messageHashArray[i]).append("\n")
                    .append("Text: ").append(messageTextArray[i]).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, report.toString());
    }

    // ========= PART 3: SAVE JSON ==========
    private void saveMessagesToJSON() {
        JSONArray jsonArray = new JSONArray();

        for (int i = 0; i < messageCount; i++) {
            JSONObject obj = new JSONObject();
            obj.put("MessageNumber", messageNumberArray[i]);
            obj.put("MessageID", messageIDArray[i]);
            obj.put("MessageHash", messageHashArray[i]);
            obj.put("Recipient", recipientArray[i]);
            obj.put("Message", messageTextArray[i]);
            jsonArray.add(obj);
        }

        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(jsonArray.toJSONString());
            file.flush();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving JSON.");
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration.java;

import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class MessageApp {

    private ArrayList<Message> messages = new ArrayList<>();

    // Entry point for messaging menu
    public void startMessaging() {
        boolean running = true;

        while (running) {
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    addMessages();
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Coming Soon.");
                    break;
                case 3:
                    saveMessagesToJSON();
                    JOptionPane.showMessageDialog(null, "Exiting QuickChat...");
                    running = false;
                    break;
                default:
                    // Should never happen because getMenuChoice validates input
                    JOptionPane.showMessageDialog(null, "Invalid choice.");
            }
        }
    }

    // Safely get menu choice from user
    private int getMenuChoice() {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(
                    "=== QuickChat Menu ===\n" +
                    "1) Send Messages\n" +
                    "2) Show Recently Sent Messages (Coming Soon)\n" +
                    "3) Quit\n" +
                    "Enter option (1-3):"
                );

                if (input == null) return 3; // Treat Cancel as Quit

                int choice = Integer.parseInt(input.trim());
                if (choice >= 1 && choice <= 3) return choice;

                JOptionPane.showMessageDialog(null, "Invalid choice, enter 1-3.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number.");
            }
        }
    }

    // Add multiple messages
    private void addMessages() {
        int numMessages = 0;
        while (true) {
            try {
                String input = JOptionPane.showInputDialog("How many messages do you want to enter?");
                if (input == null) return; // Cancel exits
                numMessages = Integer.parseInt(input.trim());
                if (numMessages > 0) break;
                JOptionPane.showMessageDialog(null, "Enter a number greater than 0.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number.");
            }
        }

        for (int i = 1; i <= numMessages; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient for message " + i + " (+27XXXXXXXXX):");
            if (recipient == null) continue; // skip if cancelled

            String messageText = JOptionPane.showInputDialog("Enter message text for message " + i + " (max 250 chars):");
            if (messageText == null || messageText.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Message cannot be empty. Please try again.");
                i--; // repeat this message
                continue;
            }

            if (messageText.length() > 250) {
                JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                i--; // repeat this message
                continue;
            }

            Message msg = new Message(i, recipient, messageText);
            messages.add(msg);

            JOptionPane.showMessageDialog(null, msg.printMessage() + "\n" + msg.sendMessage());
        }
    }

    // Save all messages to JSON
    private void saveMessagesToJSON() {
        if (messages.isEmpty()) return; // nothing to save

        JSONArray jsonArray = new JSONArray();
        for (Message msg : messages) {
            JSONObject obj = new JSONObject();
            obj.put("MessageNumber", msg.getMessageNumber());
            obj.put("MessageID", msg.getMessageID());
            obj.put("MessageHash", msg.getMessageHash());
            obj.put("Recipient", msg.getRecipient());
            obj.put("Message", msg.getMessageText());
            jsonArray.add(obj);
        }

        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(jsonArray.toJSONString());
            file.flush();
            JOptionPane.showMessageDialog(null, "Messages saved to messages.json");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving messages: " + e.getMessage());
        }
    }
}
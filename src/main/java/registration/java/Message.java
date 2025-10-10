/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package registration.java;

public class Message {
    private int messageNumber;
    private String sender;
    private String recipient;
    private String messageText;
    private String messageID;
    private String messageHash;

    public Message(int messageNumber, String sender, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.sender = sender;
        this.recipient = recipient;
        this.messageText = messageText;

        // Message ID = first 2 letters of sender + last 2 letters of recipient + messageNumber
        this.messageID = sender.substring(0, 2).toUpperCase() + 
                         recipient.substring(recipient.length() - 2).toUpperCase() + 
                         messageNumber;

        // Message hash = combine messageText length + sender initials
        this.messageHash = messageText.hashCode() + "_" + sender.substring(0, 2).toUpperCase();
    }

    Message(int i, String recipient, String messageText) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber() { return messageNumber; }
    public String getSender() { return sender; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }

    @Override
    public String toString() {
        return "Message Number: " + messageNumber +
               "\nSender: " + sender +
               "\nRecipient: " + recipient +
               "\nMessage ID: " + messageID +
               "\nMessage Hash: " + messageHash +
               "\nMessage Text: " + messageText + "\n";
    }

    String printMessage() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String sendMessage() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}


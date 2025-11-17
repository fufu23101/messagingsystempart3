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

        this.messageID = sender.substring(0, 2).toUpperCase() +
                         recipient.substring(recipient.length() - 2).toUpperCase() +
                         messageNumber;

        this.messageHash = messageText.hashCode() + "_" + sender.substring(0, 2).toUpperCase();
    }

    // Optional: support constructor without sender
    public Message(int messageNumber, String recipient, String messageText) {
        this(messageNumber, "DEFAULT", recipient, messageText);
    }

    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber() { return messageNumber; }
    public String getSender() { return sender; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }

    public String printMessage() {
        return "To: " + recipient + "\nMessage: " + messageText;
    }

    public String sendMessage() {
        return "Message sent to " + recipient + "!";
    }

    @Override
    public String toString() {
        return "Message Number: " + messageNumber +
               "\nSender: " + sender +
               "\nRecipient: " + recipient +
               "\nMessage ID: " + messageID +
               "\nMessage Hash: " + messageHash +
               "\nMessage Text: " + messageText + "\n";
    }
}

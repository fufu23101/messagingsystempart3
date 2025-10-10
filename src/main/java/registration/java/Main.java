/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration.java;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        Registration reg;

        // ===== REGISTRATION LOOP =====
        while (true) {
            JOptionPane.showMessageDialog(null, "=== USER REGISTRATION ===");

            String firstName = JOptionPane.showInputDialog("Enter First Name:");
            String lastName = JOptionPane.showInputDialog("Enter Last Name:");
            String username = JOptionPane.showInputDialog("Enter Username:");
            String password = JOptionPane.showInputDialog("Enter Password:");
            String cellNumber = JOptionPane.showInputDialog("Enter Cell Number (+27...):");

            reg = new Registration(username, password, cellNumber, firstName, lastName);
            String registrationStatus = reg.registerUser();
            JOptionPane.showMessageDialog(null, registrationStatus);

            if (registrationStatus.startsWith("Registration successful")) {
                break; // Exit registration loop
            } else {
                JOptionPane.showMessageDialog(null, "Please try again with correct details.");
            }
        }

        // ===== LOGIN LOOP =====
        login loginObj = new login(reg);
        while (true) {
            JOptionPane.showMessageDialog(null, "=== LOGIN SECTION ===");

            String loginUsername = JOptionPane.showInputDialog("Enter Username:");
            String loginPassword = JOptionPane.showInputDialog("Enter Password:");

            String loginStatus = loginObj.returnLoginStatus(loginUsername, loginPassword);
            JOptionPane.showMessageDialog(null, loginStatus);

            if (loginStatus.startsWith("Welcome")) {
                break; // Exit login loop
            } else {
                JOptionPane.showMessageDialog(null, "Incorrect username or password. Please try again.");
            }
        }

        // ===== PART 2: QuickChat MENU =====
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat!");
        MessageApp messageApp = new MessageApp();
        messageApp.startMessaging(); // This handles the numeric menu, loops, messages, JSON storage

    }
}
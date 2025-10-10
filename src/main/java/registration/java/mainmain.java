/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration.java;

import java.util.Scanner;

public class mainmain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // REGISTRATION
        System.out.println("=== USER REGISTRATION ===");
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Cell Number (+27...): ");
        String cellNumber = input.nextLine();

        Registration reg = new Registration(username, password, cellNumber, firstName, lastName);
        String registrationStatus = reg.registerUser();
        System.out.println("\n" + registrationStatus);

        // LOGIN SECTION
        if (registrationStatus.startsWith("Registration successful")) {
            login login = new login(reg);

            System.out.println("\n=== LOGIN SECTION ===");
            System.out.print("Enter Username: ");
            String loginUsername = input.nextLine();

            System.out.print("Enter Password: ");
            String loginPassword = input.nextLine();

            System.out.println(login.returnLoginStatus(loginUsername, loginPassword));
        }

        input.close();
    }
}

//REFERENCE:
//OPENAi HELP.(2025)ChatGPT[LARGELANGUAGE MODEL].


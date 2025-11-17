/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registration.java;

/**
 *
 * @author RC_Student_lab
 */
public class Registration {
    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;

    public Registration(String username, String password, String cellNumber, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    //  Check username format
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    //  Check password complexity
    public boolean checkPasswordComplexity() {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
    }

    //  Check cellphone number format (South Africa + international)
    public boolean checkCellPhoneNumber() {
        return cellNumber.matches("^\\+27[0-9]{9}$");
    }

    //  Register user
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
        return "Registration successful for " + firstName + " " + lastName;
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellNumber() { return cellNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
//REFERENCE:
//OPENAi HELP.(2025)ChatGPT[LARGELANGUAGE MODEL].


    

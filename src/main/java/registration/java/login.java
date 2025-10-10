/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration.java;

/**
 *
 * @author RC_Student_lab
 */
public class login {
    private Registration registeredUser;

    public login(Registration registeredUser) {
        this.registeredUser = registeredUser;
    }

    //  Check login
    public boolean loginUser(String username, String password) {
        return registeredUser.getUsername().equals(username) &&
               registeredUser.getPassword().equals(password);
    }

    //  Return login status
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + registeredUser.getFirstName() + " " + registeredUser.getLastName() + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
//REFERENCE:
//OPENAi HELP.(2025)ChatGPT[LARGELANGUAGE MODEL].
    



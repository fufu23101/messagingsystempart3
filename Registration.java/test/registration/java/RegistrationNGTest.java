/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package registration.java;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationNGTest {

    private Registration validRegistration;
    private Registration invalidUsernameReg;
    private Registration weakPasswordReg;
    private Registration invalidPhoneReg;

    @BeforeClass
    public void setUpClass() throws Exception {
        // Create test instances before all tests run
        validRegistration = new Registration("kyl_1", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");
        invalidUsernameReg = new Registration("kyle", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");
        weakPasswordReg = new Registration("kyl_1", "password", "+27838968976", "Kyle", "Smith");
        invalidPhoneReg = new Registration("kyl_1", "Ch&&sec@ke99!", "08966553", "Kyle", "Smith");
    }

    @AfterClass
    public void tearDownClass() throws Exception {
        // Clean up if needed
    }

    @Test
    public void testCheckUserName() {
        assertTrue(validRegistration.checkUserName());
        assertFalse(invalidUsernameReg.checkUserName());
    }

    @Test
    public void testCheckPasswordComplexity() {
        assertTrue(validRegistration.checkPasswordComplexity());
        assertFalse(weakPasswordReg.checkPasswordComplexity());
    }

    @Test
    public void testCheckCellPhoneNumber() {
        assertTrue(validRegistration.checkCellPhoneNumber());
        assertFalse(invalidPhoneReg.checkCellPhoneNumber());
    }

    @Test
    public void testRegisterUser() {
        String successMessage = validRegistration.registerUser();
        assertTrue(successMessage.startsWith("Registration successful"));

        String failUsername = invalidUsernameReg.registerUser();
        assertTrue(failUsername.contains("Username is not correctly formatted"));

        String failPassword = weakPasswordReg.registerUser();
        assertTrue(failPassword.contains("Password is not correctly formatted"));

        String failPhone = invalidPhoneReg.registerUser();
        assertTrue(failPhone.contains("Cell number is incorrectly formatted"));
    }

    @Test
    public void testGetters() {
        assertEquals(validRegistration.getUsername(), "kyl_1");
        assertEquals(validRegistration.getPassword(), "Ch&&sec@ke99!");
        assertEquals(validRegistration.getCellNumber(), "+27838968976");
        assertEquals(validRegistration.getFirstName(), "Kyle");
        assertEquals(validRegistration.getLastName(), "Smith");
    }
}

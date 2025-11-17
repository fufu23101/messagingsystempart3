/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package login.java; 
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import registration.java.Registration;
import registration.java.login;

public class loginNGTest {

    private login login;

    @BeforeClass
    public void setUpClass() {
        Registration reg = new Registration("kyl_1", "Ch&&sec@ke99!", "+27838968976", "Kyle", "Smith");
        login = new login(reg);
    }

    @AfterClass
    public void tearDownClass() {
        login = null;
    }

    @Test
    public void testLoginUserSuccess() {
        boolean result = login.loginUser("kyl_1", "Ch&&sec@ke99!");
        assertTrue(result, "Expected login to succeed with correct credentials.");
    }

    @Test
    public void testLoginUserFailure() {
        boolean result = login.loginUser("wrong_user", "wrong_pass");
        assertFalse(result, "Expected login to fail with incorrect credentials.");
    }

    @Test
    public void testReturnLoginStatusSuccess() {
        String status = login.returnLoginStatus("kyl_1", "Ch&&sec@ke99!");
        assertTrue(status.contains("Welcome"), "Expected welcome message.");
    }

    @Test
    public void testReturnLoginStatusFailure() {
        String status = login.returnLoginStatus("wrong_user", "wrong_pass");
        assertTrue(status.contains("incorrect"), "Expected failure message.");
    }
}

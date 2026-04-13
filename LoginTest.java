import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {
    
    private Login login;
    
    @BeforeEach
    public void setUp() {
        login = new Login();
    }
    
    // ========== assertEquals Tests ==========
    
    @Test
    public void testUsernameCorrectlyFormatted() {
        boolean result = login.checkUserName("kyl_1");
        assertTrue(result);
        System.out.println("Test: Username 'kyl_1' - Username successfully captured.");
    }
    
    @Test
    public void testUsernameIncorrectlyFormatted() {
        boolean result = login.checkUserName("kylellili");
        assertFalse(result);
        System.out.println("Test: Username 'kylellili' - Username is not correctly formatted");
    }
    
    @Test
    public void testPasswordMeetsComplexity() {
        boolean result = login.checkPasswordComplexity("Ch&sec@ke99!");
        assertTrue(result);
        System.out.println("Test: Password 'Ch&sec@ke99!' - Password successfully captured.");
    }
    
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        boolean result = login.checkPasswordComplexity("password");
        assertFalse(result);
        System.out.println("Test: Password 'password' - Password is not correctly formatted");
    }
    
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        boolean result = login.checkCellPhoneNumber("+27838968976");
        assertTrue(result);
        System.out.println("Test: Phone '+27838968976' - Cell number successfully captured.");
    }
    
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        boolean result = login.checkCellPhoneNumber("08966553");
        assertFalse(result);
        System.out.println("Test: Phone '08966553' - Cell number is incorrectly formatted");
    }
    
    // ========== assertTrue/assertFalse Tests ==========
    
    @Test
    public void testLoginSuccessful() {
        login.registerUser("j_doe", "MyP@ssw0rd", "John", "Doe", "+27831234567");
        boolean result = login.loginUser("j_doe", "MyP@ssw0rd");
        assertTrue(result);
        System.out.println("Test: Login Successful - True");
    }
    
    @Test
    public void testLoginFailed() {
        login.registerUser("j_doe", "MyP@ssw0rd", "John", "Doe", "+27831234567");
        boolean result = login.loginUser("j_doe", "wrongpassword");
        assertFalse(result);
        System.out.println("Test: Login Failed - False");
    }
    
    @Test
    public void testUsernameCorrectlyFormattedTrue() {
        assertTrue(login.checkUserName("j_doe"));
        System.out.println("Test: Username 'j_doe' - True");
    }
    
    @Test
    public void testUsernameIncorrectlyFormattedFalse() {
        assertFalse(login.checkUserName("johndoe"));
        System.out.println("Test: Username 'johndoe' - False");
    }
    
    @Test
    public void testPasswordMeetsComplexityTrue() {
        assertTrue(login.checkPasswordComplexity("MyP@ssw0rd"));
        System.out.println("Test: Password 'MyP@ssw0rd' - True");
    }
    
    @Test
    public void testPasswordDoesNotMeetComplexityFalse() {
        assertFalse(login.checkPasswordComplexity("weak"));
        System.out.println("Test: Password 'weak' - False");
    }
    
    @Test
    public void testCellPhoneCorrectlyFormattedTrue() {
        assertTrue(login.checkCellPhoneNumber("+1234567890"));
        System.out.println("Test: Phone '+1234567890' - True");
    }
    
    @Test
    public void testCellPhoneIncorrectlyFormattedFalse() {
        assertFalse(login.checkCellPhoneNumber("0831234567"));
        System.out.println("Test: Phone '0831234567' - False");
    }
}
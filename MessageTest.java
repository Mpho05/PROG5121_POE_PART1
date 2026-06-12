import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {
    private Message message;
    
    @Test
    public void testMessageLengthSuccess() {
        message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = message.checkMessageLength();
        assertEquals("Message ready to send.", result);
    }
    
    @Test
    public void testMessageLengthFailure() {
        String longMessage = "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. " +
                             "This is a very long message that exceeds 250 characters. ";
        message = new Message("+27718693002", longMessage);
        String result = message.checkMessageLength();
        assertTrue(result.contains("Message exceeds 250 characters by"));
    }
    
    @Test
    public void testRecipientCorrectlyFormatted() {
        message = new Message("+27718693002", "Test message");
        String result = message.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    @Test
    public void testRecipientIncorrectlyFormatted() {
        message = new Message("08575975889", "Test message");
        String result = message.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }
    
    @Test
    public void testMessageHash() {
        message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = message.createMessageHash();
        // Hash format: XX:X:FIRSTWORDLASTWORD
        assertNotNull(hash);
        assertTrue(hash.length() > 0);
    }
    
    @Test
    public void testMessageIDCreated() {
        message = new Message("+27718693002", "Test message");
        assertNotNull(message.getMessageID());
        assertTrue(message.getMessageID().length() <= 10);
    }
}
    


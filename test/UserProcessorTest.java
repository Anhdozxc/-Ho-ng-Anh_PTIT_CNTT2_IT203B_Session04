import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserProcessorTest {
    UserProcessor processor;
    // Khoi tao doi tuong truoc moi test
    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }
    // TC01: Email hop le
    @Test
    void testValidEmail() {
        String result = processor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result);
    }
    // TC02: Email thieu ky tu @
    @Test
    void testEmailMissingAtSymbol() {

        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail("usergmail.com");
        });
    }
    // TC03: Email co @ nhung khong co ten mien
    @Test
    void testEmailMissingDomain() {

        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail("user@");
        });
    }
    // TC04: Kiem tra chuan hoa email ve lowercase
    @Test
    void testEmailNormalizationToLowercase() {

        String result = processor.processEmail("Example@Gmail.com");

        assertEquals("example@gmail.com", result);
    }
}
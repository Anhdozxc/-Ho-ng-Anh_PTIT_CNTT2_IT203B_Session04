import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class UserValidatorTest {
    // TC01: username hop le
    @Test
    void testValidUsername() {
        // Arrange
        UserValidator validator = new UserValidator();
        String username = "user123";
        // Act
        boolean result = validator.isValidUsername(username);
        // Assert
        assertTrue(result);
    }
    // TC02: username qua ngan
    @Test
    void testUsernameTooShort() {
        UserValidator validator = new UserValidator();
        String username = "abc";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }
    // TC03: username chua khoang trang
    @Test
    void testUsernameContainsSpace() {
        UserValidator validator = new UserValidator();
        String username = "user name";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }
}
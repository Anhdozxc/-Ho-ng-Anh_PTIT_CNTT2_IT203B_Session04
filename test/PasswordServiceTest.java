import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class PasswordServiceTest {
    PasswordService service = new PasswordService();
    @Test
    void testPasswordStrengthLevels() {
        assertAll(
                // TC01: Mat khau manh
                () -> assertEquals("Mạnh", service.evaluatePasswordStrength("Abc123!@")),
                // TC02: Thieu chu hoa
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("abc123!@")),
                // TC03: Thieu chu thuong
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("ABC123!@")),

                // TC04: Thieu so
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("Abcdef!@")),
                // TC05: Thieu ky tu dac biet
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("Abc12345")),

                // TC06: Mat khau qua ngan
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("Ab1!")),
                // TC07: Chi co chu thuong
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("password")),
                // TC08: Chu hoa + so
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("ABC12345"))

        );
    }
}
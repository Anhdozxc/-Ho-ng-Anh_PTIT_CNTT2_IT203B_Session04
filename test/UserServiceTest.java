import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class UserServiceTest {

    // TC01: Kiem tra gia tri bien hop le (18 tuoi)
    @Test
    void testAge18() {
        UserService service = new UserService();
        boolean result = service.checkRegistrationAge(18);
        assertEquals(true, result);
    }
    // TC02: Kiem tra nho hon tuoi yeu cau (17)
    @Test
    void testAge17() {
        UserService service = new UserService();
        boolean result = service.checkRegistrationAge(17);
        assertEquals(false, result);
    }
    // TC03: Kiem tra du lieu khong hop le (tuoi am)
    @Test
    void testAgeNegative() {
        UserService service = new UserService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.checkRegistrationAge(-1);
        });
    }
}
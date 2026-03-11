import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class AccessServiceTest {
    AccessService service = new AccessService();
    User user;
    // ADMIN
    @Test
    void testAdminDeleteUser() {

        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertTrue(result);
    }
    @Test
    void testAdminLockUser() {

        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertTrue(result);
    }
    @Test
    void testAdminViewProfile() {

        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }
    //  MODERATOR

    @Test
    void testModeratorDeleteUser() {

        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertFalse(result);
    }
    @Test
    void testModeratorLockUser() {

        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertTrue(result);
    }

    @Test
    void testModeratorViewProfile() {

        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }

    // USER

    @Test
    void testUserDeleteUser() {

        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertFalse(result);
    }

    @Test
    void testUserLockUser() {

        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertFalse(result);
    }

    @Test
    void testUserViewProfile() {

        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }
    // Don dep doi tuong sau moi test
    @AfterEach
    void tearDown() {
        user = null;
    }
}
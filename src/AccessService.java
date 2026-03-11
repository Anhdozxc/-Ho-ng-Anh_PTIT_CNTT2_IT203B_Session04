public class AccessService {
    public boolean canPerformAction(User user, Action action) {
        Role role = user.getRole();
        // ADMIN co tat ca quyen
        if (role == Role.ADMIN) {
            return true;
        }
        // MODERATOR
        if (role == Role.MODERATOR) {
            if (action == Action.DELETE_USER) {
                return false;
            }
            return true; // lock user + view profile
        }
        // USER
        if (role == Role.USER) {

            if (action == Action.VIEW_PROFILE) {
                return true;
            }
            return false;
        }
        return false;
    }
}
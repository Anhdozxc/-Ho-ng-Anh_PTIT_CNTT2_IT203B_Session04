public class UserValidator {
    public boolean isValidUsername(String username) {
        // kiem tra null
        if (username == null) {
            return false;
        }
        // do dai tu 6 den 20
        if (username.length() < 6 || username.length() > 20) {
            return false;
        }
        // khong duoc chua khoang trang
        if (username.contains(" ")) {
            return false;
        }
        return true;
    }
}
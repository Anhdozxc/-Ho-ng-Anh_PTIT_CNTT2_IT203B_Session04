public class PasswordService {
    public String evaluatePasswordStrength(String password) {
        // Neu mat khau ngan hon 8 ky tu -> Yeu
        if (password.length() < 8) {
            return "Yếu";
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else {
                hasSpecial = true;
            }
        }
        // Neu du tat ca dieu kien -> Manh
        if (hasUpper && hasLower && hasNumber && hasSpecial) {
            return "Mạnh";
        }
        // Neu co do dai >=8 nhung thieu dieu kien -> Trung binh
        if (hasUpper || hasLower || hasNumber || hasSpecial) {
            return "Trung bình";
        }
        return "Yếu";
    }
}
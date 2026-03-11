public class UserProcessor {
    public String processEmail(String email) {
        // Kiem tra email co ky tu @ khong
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email khong hop le");
        }
        // Tach phan truoc va sau @
        String[] parts = email.split("@");
        // Neu khong co ten mien sau @ thi loi
        if (parts.length < 2 || parts[1].length() == 0) {
            throw new IllegalArgumentException("Email khong hop le");
        }
        // Chuan hoa email ve chu thuong
        return email.toLowerCase();
    }
}
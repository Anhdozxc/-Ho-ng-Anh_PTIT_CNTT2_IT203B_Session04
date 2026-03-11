public class UserService {

    public boolean checkRegistrationAge(int age) {
        // Neu tuoi am thi nem ra ngoai le
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi khong hop le");
        }
        // Neu du 18 tuoi tro len thi duoc dang ky
        if (age >= 18) {
            return true;
        }
        // Nho hon 18 thi khong du dieu kien
        return false;
    }
}
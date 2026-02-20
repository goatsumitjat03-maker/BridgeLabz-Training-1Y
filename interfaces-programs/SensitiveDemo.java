interface SensitiveData {}

class SecureRecord implements SensitiveData {
    String secret = "encrypted123";
}

public class SensitiveDemo {
    public static void main(String[] args) {
        SecureRecord s = new SecureRecord();
        if (s instanceof SensitiveData) {
            System.out.println("SecureRecord marked for encryption");
        }
    }
}
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println("Profesional123: " + encoder.encode("Profesional123"));
        System.out.println("Password123: " + encoder.encode("Password123"));
    }
}
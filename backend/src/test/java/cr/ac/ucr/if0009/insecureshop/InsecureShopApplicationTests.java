package cr.ac.ucr.if0009.insecureshop;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
class InsecureShopApplicationTests {

    @Test
    void contextLoads() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
        String[] passwords = {
            "ClaveSegura2026!",
            "MariaPass2026*",
            "Alejandro2026#",
            "LuciaKey2026$",
            "AdminRoot2026#"
        };
        for (String pass : passwords) {
            System.out.println("BCRYPT_RESULT:" + pass + ":" + encoder.encode(pass));
        }
    }
}

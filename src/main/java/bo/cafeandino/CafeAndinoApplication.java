package bo.cafeandino;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Equivale a: @Configuration + @EnableAutoConfiguration + @ComponentScan
public class CafeAndinoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CafeAndinoApplication.class, args);
        // Spring Boot:
        // 1. Levanta el servidor Tomcat embebido en puerto 8080
        // 2. Conecta a PostgreSQL cafe_andino via HikariCP
        // 3. Hibernate crea/actualiza las tablas
        // 4. Registra todos los @RestController
    }
}
package bo.cafeandino.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                    // Permite llamadas desde el frontend local
                    .allowedOrigins(
                        "http://localhost:3000",  // React
                        "http://localhost:4200"   // Angular
                    )
                    .allowedMethods("GET","POST","PUT","DELETE","PATCH")
                    .allowedHeaders("*")
                    .allowCredentials(true)
                    .maxAge(3600);
            }
        };
    }
}
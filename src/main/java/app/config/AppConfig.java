package app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import java.util.Timer;

@Configuration
@ComponentScan("app.model")
public class AppConfig {

    @Bean
    public Timer timer() {
        return new Timer();
    }
}

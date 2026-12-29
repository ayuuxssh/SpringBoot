package in.ayush;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.ayush")
public class AppConfig {
       @Bean
    public User createUser()
    {
        return new User("Aayush",21);
    }
}

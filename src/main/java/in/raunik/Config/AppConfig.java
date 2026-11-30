package in.raunik.Config;

import in.raunik.DB.DatabaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.raunik")
public class AppConfig {
    @Bean(initMethod = "init",destroyMethod = "cleanUp")
    public DatabaseConnection databaseConnection(){
        return new DatabaseConnection();
    }
}

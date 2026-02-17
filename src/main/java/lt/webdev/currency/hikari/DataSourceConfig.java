package lt.webdev.currency.hikari;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {
    @Bean
    public DataSource dataSource() {
        System.out.println(">>> Hikari DataSource bean is being created!");
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:h2:mem:currencydb");
        config.setUsername("sa");
        config.setPassword("");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setIdleTimeout(30000);
        config.setMaxLifetime(600000);
        config.setConnectionTimeout(3000);
        config.setPoolName("H2HikariPool");

        return new HikariDataSource(config);
    }
}

package ch.rts.infominute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class InfominuteApplication {

    public static void main(String[] args) {
        SpringApplication.run(InfominuteApplication.class, args);
    }

}

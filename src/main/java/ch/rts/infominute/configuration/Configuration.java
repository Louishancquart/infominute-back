package ch.rts.infominute.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;
import org.springframework.web.reactive.config.WebFluxConfigurerComposite;

@org.springframework.context.annotation.Configuration
public class Configuration {

    // TODO:
    @Bean
    public WebFluxConfigurer corsConfigurer() {
        return new WebFluxConfigurerComposite() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/articles").allowedOrigins("*");
                registry.addMapping("/articles/stream").allowedOrigins("*");
                registry.addMapping("/articles/*").allowedOrigins("*");
            }
        };
    }
}

package ch.rts.infominute;

import ch.rts.infominute.dto.ArticleDto;
import ch.rts.infominute.model.Article;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDateTime;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureWebTestClient
class InfominuteApplicationTests {

    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    private ReactiveMongoTemplate reactiveMongoTemplate;

    @BeforeEach
    public void setup(){
        reactiveMongoTemplate.dropCollection(Article.class).block();
    }

    @Test
    void contextLoads() {
    }

    @Test
    @DisplayName("should return a created article")
    public void shouldCreateAndGetAnArticle(){
        // given
        ArticleDto articleDto = new ArticleDto("1", "titre", LocalDateTime.now(), "content");

        // when
        webTestClient.post().uri("/api/v1/articles")
                .bodyValue(articleDto)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody()
                .jsonPath("$.title").isEqualTo("titre");


        // then
        webTestClient.get().uri("/api/v1/articles/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.title").isEqualTo("titre")
                .jsonPath("$.id").isEqualTo("1");
    }
}

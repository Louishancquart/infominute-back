package ch.rts.infominute.repository;

import ch.rts.infominute.model.Article;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Repository
public interface ArticleRepository extends ReactiveMongoRepository<Article,String> {

    Flux<Article> findAllByTimeAfterOrderByTimeDesc(LocalDateTime timestamp);
}

package ch.rts.infominute.service;

import ch.rts.infominute.dto.ArticleDto;
import ch.rts.infominute.repository.ArticleRepository;
import ch.rts.infominute.utils.AppUtils;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.sql.Timestamp;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    private final Sinks.Many<ArticleDto> sink = Sinks.many().multicast().onBackpressureBuffer();

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public Flux<ArticleDto> getAllArticles(){
        return articleRepository.findAll().map(AppUtils::entityToDto);
    }

    public Mono<ArticleDto> getArticle(String id){
        return articleRepository.findById(id).map(AppUtils::entityToDto);
    }

    public Mono<ArticleDto> saveArticle(Mono<ArticleDto> articleDto){
        return articleDto.map(AppUtils::dtoToEntity)
                .flatMap(articleRepository::insert)
                .map(AppUtils::entityToDto)
                .doOnSuccess(dto -> sink.tryEmitNext(dto))
                .doOnError(System.out::println);
    }

    public boolean deleteArticle(String id) {
            articleRepository.deleteById(id).block();
        return true;
    }


    public Flux<ArticleDto> getArticlesSince(Timestamp timestamp) {
        return articleRepository.findAllByTimeAfter(timestamp.toLocalDateTime())
                .map(AppUtils::entityToDto)
                .doOnNext(sink::tryEmitNext)
                .doOnError(err -> System.out.println("error: " + err ));

//        return sink.asFlux();
    }


}

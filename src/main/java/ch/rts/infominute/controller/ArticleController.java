package ch.rts.infominute.controller;

import ch.rts.infominute.dto.ArticleDto;
import ch.rts.infominute.service.ArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    private ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // GET
    @GetMapping( produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ArticleDto> getAllArticlesAsAStreamSince(@RequestParam( required = false) LocalDateTime dateTime ){
        if(dateTime == null) dateTime = LocalDateTime.of(1970, 1,1,0,0);
        return articleService.getArticlesSince(dateTime);
    }

    @GetMapping("/{id}")
    public Mono<ArticleDto> getArticleWithId(@PathVariable String id){
        return articleService.getArticle(id);
    }



    // POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ArticleDto> postArticle(@RequestBody Mono<ArticleDto> articleDto){
        return articleService.saveArticle(articleDto);
    }

    // PUT
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public Mono<ArticleDto> putArticle(@RequestBody Mono<ArticleDto> articleDto){
        return articleService.saveArticle(articleDto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteArticle(@PathVariable String id){
        articleService.deleteArticle(id);
    }




}

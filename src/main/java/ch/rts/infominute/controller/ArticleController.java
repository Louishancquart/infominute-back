package ch.rts.infominute.controller;

import ch.rts.infominute.dto.ArticleDto;
import ch.rts.infominute.service.ArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.sql.Timestamp;

@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    private ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

//    @GetMapping
//    public Flux<ArticleDto> getAllArticles(){
//        return articleService.getAllArticles();
//    }

    @GetMapping( produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ArticleDto> getAllArticlesAsAStreamSince(@RequestParam Timestamp timestamp ){
        return articleService.getArticlesSince(timestamp);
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
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ArticleDto> putArticle(@RequestBody Mono<ArticleDto> articleDto){
        return articleService.saveArticle(articleDto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean deleteArticle(@PathVariable String id){
        return articleService.deleteArticle(id);
    }




}

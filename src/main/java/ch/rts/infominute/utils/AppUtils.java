package ch.rts.infominute.utils;

import ch.rts.infominute.dto.ArticleDto;
import ch.rts.infominute.model.Article;
import org.springframework.beans.BeanUtils;

public class AppUtils {

    public static ArticleDto entityToDto(Article a){
        ArticleDto dto = new ArticleDto();
        BeanUtils.copyProperties(a, dto);
        return dto;
    }

    public static Article dtoToEntity(ArticleDto dto){
        Article  a = new Article();
        BeanUtils.copyProperties(dto, a);
        return a;
    }
}

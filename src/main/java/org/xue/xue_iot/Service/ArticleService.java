package org.xue.xue_iot.Service;

import org.springframework.stereotype.Service;
import org.xue.xue_iot.pojo.Article;
import org.xue.xue_iot.pojo.ArticleRequest;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.pojo.Tag;

import java.util.List;
public interface ArticleService {
    public void createArticle(ArticleRequest request, String username);
    public Article getArticleById(Long id);
    public Result updateArticle(ArticleRequest request,Long id);
}

package org.xue.xue_iot.Service;

import org.xue.xue_iot.pojo.Article;
import org.xue.xue_iot.pojo.ArticleRequest;
import org.xue.xue_iot.pojo.Result;

public interface ArticleService {
    public Result createArticle(ArticleRequest request, String username);
    public Article getArticleById(Long id);
    public Result updateArticle(ArticleRequest request,Long id);
    public Long countArticle(String category,String tag);
    public Result findArticleByPage(int size,int page,String category,String tag,String sort);
    public Result deleteById(Long id);
}

package org.xue.xue_iot.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Service.ArticleService;
import org.xue.xue_iot.Service.CategoryService;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.Service.TagService;
import org.xue.xue_iot.pojo.*;
import org.xue.xue_iot.utils.JWTutil;

import java.util.List;

@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    TagService tagService;

    @Autowired
    CommentService commentService;

    @Autowired
    CategoryService categoryService;

    @PostMapping("/create")
    public Result createArticle(@RequestBody ArticleRequest request, HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization");
        String username = JWTutil.parseToken(token).get("username").toString();

        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return Result.fail("标题不能为空");
        }
        if (request.getContent() == null || request.getContent().trim().isEmpty()) {
            return Result.fail("正文内容不能为空");
        }

        articleService.createArticle(request, username);
        return Result.success();
    }
//3. **查询单篇文章（详情）**
//
//            * 根据文章ID查询完整内容
//   * 需同时返回：文章信息、作者信息、分类信息、标签列表、该文章下的所有评论
    @RequestMapping("/get/{articleId}")
    public Result getArticleById(@PathVariable Long articleId) {
        Article article = articleService.getArticleById(articleId);
        if(article == null){
            return Result.fail("文章不存在");
        }
        else{
            List<String> tag = tagService.findByArticleId(articleId);
            List<Comment> comment = commentService.findByArticleId(articleId);
            List<String> category = categoryService.getAllCategoriesById(articleId);
            article.setTags(tag);
            article.setComments(comment);
            article.setCategories(category);
            return Result.success(article);
        }
    }
    @PostMapping("/update/{articleId}")
    public Result updateArticle(@RequestBody ArticleRequest request,@PathVariable Long articleId) {
        if (articleService.getArticleById(articleId) == null) {
            return Result.fail("文章不存在");
        } else {
            return articleService.updateArticle(request, articleId);
        }
    }

}

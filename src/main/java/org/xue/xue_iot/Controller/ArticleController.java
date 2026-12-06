package org.xue.xue_iot.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Service.ArticleService;
import org.xue.xue_iot.Service.CategoryService;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.Service.TagService;
import org.xue.xue_iot.pojo.*;
import org.xue.xue_iot.utils.JWTutil;
import org.xue.xue_iot.utils.PermissionUtil;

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
        return articleService.createArticle(request, username);
    }
//3. **查询单篇文章（详情）**
//
//            * 根据文章ID查询完整内容
//   * 需同时返回：文章信息、作者信息、分类信息、标签列表、该文章下的所有评论
    @RequestMapping("/get/{articleId}")
    public Result getArticleById(@PathVariable Long articleId) {
        Article article = articleService.getArticleById(articleId);
        if(article == null){
            throw new BusinessException(ErrorCode.NOT_FOUND,"文章不存在");
        }
            List<String> tag = tagService.findByArticleId(articleId);
            List<Comment> comment = commentService.findByArticleId(articleId);
            List<String> category = categoryService.getAllCategoriesById(articleId);
            article.setTags(tag);
            article.setComments(comment);
            article.setCategories(category);
            return Result.success(article);
    }
    @PostMapping("/update/{articleId}")
    public Result updateArticle(@RequestBody ArticleRequest request,@PathVariable Long articleId) {
            PermissionUtil.isAuthor(articleId);
            return articleService.updateArticle(request, articleId);
    }

    @GetMapping("/findArticleByPage")
    public Result findArticleByPage(@RequestParam(defaultValue = "10") int size,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(required = false) String category,
                                    @RequestParam(required = false) String tag,
                                    @RequestParam(defaultValue = "desc") String sort
    ) {
        return articleService.findArticleByPage(size,page,category,tag,sort);
    }
}

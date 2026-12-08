package org.xue.xue_iot.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Service.*;
import org.xue.xue_iot.pojo.*;
import org.xue.xue_iot.utils.JWTutil;
import org.xue.xue_iot.utils.PermissionUtil;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/v1/articles")
@Tag(name = "文章管理", description = "文章的增删改查与分页查询")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    TagService tagService;

    @Autowired
    CommentService commentService;

    @Autowired
    CategoryService categoryService;

    @Autowired
    UserService userService;

    @PostMapping("/create")
    @Operation(summary = "创建文章", description = "需要登录，自动从 token 中获取作者信息")
    public Result createArticle(@Valid@RequestBody ArticleRequest request, HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization");
        String username = JWTutil.parseTokenFromHeader(token).get("username").toString();
        return articleService.createArticle(request, username);
    }
//3. **查询单篇文章（详情）**
//
//            * 根据文章ID查询完整内容
//   * 需同时返回：文章信息、作者信息、分类信息、标签列表、该文章下的所有评论
    @PostMapping("/get/{articleId}")
    @Operation(summary = "查询文章详情", description = "返回文章信息、作者信息、分类列表、标签列表和评论")
    public Result getArticleById(@Parameter(description = "文章ID") @PathVariable Long articleId) {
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
            User u = userService.findByUsername(article.getAuthor());
            if(u == null){
                throw new BusinessException(ErrorCode.NOT_FOUND,"用户不存在");
            }
            u.setPassword("********");
            return Result.success(Map.of("article", article, "author", u));
    }
    @PostMapping("/update/{articleId}")
    @Operation(summary = "更新文章", description = "仅作者本人可更新")
    public Result updateArticle(@Valid @RequestBody ArticleRequest request,
                                @Parameter(description = "文章ID") @PathVariable Long articleId) {
            PermissionUtil.isAuthor(articleId);
            return articleService.updateArticle(request, articleId);
    }

    @GetMapping("/findArticleByPage")
    @Operation(summary = "分页查询文章", description = "支持按分类、标签筛选，按时间排序")
    public Result findArticleByPage(
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "分类名称（可选）") @RequestParam(required = false) String category,
            @Parameter(description = "标签名称（可选）") @RequestParam(required = false) String tag,
            @Parameter(description = "排序方式：ASC/DESC") @RequestParam(defaultValue = "DESC") String sort
    ) {
        return articleService.findArticleByPage(size,page,category,tag,sort);
    }
    @DeleteMapping("/deleteById/{articleId}")
    @Operation(summary = "删除文章", description = "仅作者本人可删除")
    public Result deleteById(@Parameter(description = "文章ID") @PathVariable Long articleId) {
        PermissionUtil.isAuthor(articleId);
        return articleService.deleteById(articleId);
    }
}

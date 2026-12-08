package org.xue.xue_iot.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.utils.JWTutil;
import org.xue.xue_iot.utils.PermissionUtil;

@RestController
@RequestMapping("/api/v1/comment")
@Tag(name = "评论管理", description = "文章评论的创建和删除")
public class CommentController {
    @Autowired
    private CommentService commentService;
    @PostMapping("/create/{articleId}")
    @Operation(summary = "创建评论", description = "需要登录，为指定文章添加评论")
    public Result createComment(@Parameter(description = "评论内容") @RequestParam("comment") String comment,
                                @Parameter(description = "文章ID") @PathVariable Long articleId,
                                HttpServletRequest request){
        String token = request.getHeader("Authorization");
        String username = JWTutil.parseTokenFromHeader(token).get("username").toString();
        return commentService.createComment(comment,articleId,username);
    }
    @DeleteMapping("/delete/{commentId}")
    @Operation(summary = "删除评论", description = "文章作者或评论发布者均可删除")
    public Result deleteById(@Parameter(description = "评论ID") @PathVariable Long commentId){
        Long articleId = commentService.findArticleIdByCommentId(commentId);
        PermissionUtil.isAuthorOrCommentOwner(articleId,commentId);
        return commentService.deleteById(commentId);
    }
}

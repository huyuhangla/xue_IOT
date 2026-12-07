package org.xue.xue_iot.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.utils.JWTutil;
import org.xue.xue_iot.utils.PermissionUtil;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;
    @PostMapping("/create/{articleId}")
    public Result createComment(@RequestParam("comment") String comment, @PathVariable Long articleId, HttpServletRequest request){
        String token = request.getHeader("Authorization");
        String username = JWTutil.parseTokenFromHeader(token).get("username").toString();
        return commentService.createComment(comment,articleId,username);
    }
    @DeleteMapping("/delete/{commentId}")
    public Result deleteById(@PathVariable Long commentId){
        Long articleId = commentService.findArticleIdByCommentId(commentId);
        PermissionUtil.isAuthorOrCommentOwner(articleId,commentId);
        return commentService.deleteById(commentId);
    }
}

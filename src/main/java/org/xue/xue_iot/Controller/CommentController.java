package org.xue.xue_iot.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Service.CommentService;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.utils.JWTutil;
@RestController
@RequestMapping("/api/v1/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;
    @PostMapping("/create/{articleId}")
    public Result createComment(@PathParam("comment") String comment, @PathVariable Long articleId, HttpServletRequest request){
        String token = request.getHeader("Authorization");
        String username = JWTutil.parseToken(token).get("username").toString();
        return commentService.createComment(comment,articleId,username);
    }
}

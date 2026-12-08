package org.xue.xue_iot.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.Service.UserService;
import org.xue.xue_iot.pojo.ErrorCode;
import org.xue.xue_iot.pojo.Result;
import org.xue.xue_iot.pojo.User;
import org.xue.xue_iot.pojo.UserRegisterRequest;
import org.xue.xue_iot.utils.JWTutil;
import org.xue.xue_iot.utils.MD5Util;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
@Tag(name = "用户管理", description = "注册、登录、查询用户信息")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/findByUsername")
    @Operation(summary = "根据用户名查询用户")
    public User findByUsername(@Parameter(description = "用户名") String username) {
        return userService.findByUsername(username);
    }
    @PostMapping("/register")
    @Operation(summary = "用户注册",description = "字段：用户名（唯一）、密码（需≥6位）、邮箱")
    public Result register(@Valid @RequestBody UserRegisterRequest userRegisterRequest) {
     /*字段：用户名（唯一）、密码（需加密）、邮箱
     要求：用户名不能为空且唯一，密码长度 ≥ 6 位*/
        User u = findByUsername(userRegisterRequest.getUsername());
        if(u != null){
            throw new BusinessException(ErrorCode.PARAM_INVALID, "用户名已存在");
        }
        userService.register(userRegisterRequest.getUsername(),
                MD5Util.md5(userRegisterRequest.getPassword()),
                userRegisterRequest.getEmail());
        return Result.success();
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "返回 JWT token，后续请求需在 Authorization 头中携带")
    public Result login(@Parameter(description = "用户名") String username,
                        @Parameter(description = "密码") String password) {
        User u = findByUsername(username);//判断用户是否存在
        if(u != null) {
            //userService.login(username, password);
            if(MD5Util.md5(password).equals(u.getPassword())) {
                Map<String,Object> claim = new HashMap<>();
                claim.put("username", u.getUsername());
                claim.put("email", u.getEmail());
                String token = JWTutil.getToken(claim);
                return Result.success(token);
            }
        }
        throw new BusinessException(ErrorCode.UNAUTHORIZED, "用户名或密码错误");
    }

    @GetMapping("/getall")
    @Operation(summary = "获取当前登录用户信息", description = "需要登录，从 token 中解析用户身份")
    public Result getAllInformation(HttpServletRequest request){
        String token = request.getHeader("Authorization");
        User u = findByUsername(JWTutil.parseTokenFromHeader(token).get("username").toString());
        u.setPassword("*******");
        return Result.success(u);
    }
}

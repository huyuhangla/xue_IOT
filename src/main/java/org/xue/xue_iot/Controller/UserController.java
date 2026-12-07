package org.xue.xue_iot.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/findByUsername")
    public User findByUsername(String username) {
        return userService.findByUsername(username);
    }
    @PostMapping("/register")
    public Result register(@Valid UserRegisterRequest userRegisterRequest) {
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
    public Result login(String username, String password) {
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
    public Result getAllInformation(HttpServletRequest request){
        String token = request.getHeader("Authorization");
        User u = findByUsername(JWTutil.parseTokenFromHeader(token).get("username").toString());
        return Result.success(u);
    }
}

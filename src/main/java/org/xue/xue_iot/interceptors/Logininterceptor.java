package org.xue.xue_iot.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.xue.xue_iot.Exception.BusinessException;
import org.xue.xue_iot.pojo.ErrorCode;
import org.xue.xue_iot.utils.JWTutil;


@Component
public class Logininterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String token = request.getHeader("Authorization");
        if (token == null || token.trim().isEmpty()) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "缺少 Authorization 请求头");
        }
        String rawToken;
        if (token.startsWith("Bearer ")) {
            rawToken = token.substring(7);
        } else {
            rawToken = token;
        }

        try {
            if (JWTutil.parseToken(rawToken).get("username") == null) {
                throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 无效");
            }
            return true;
        } catch (BusinessException be) {
            throw be;
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED, "Token 已过期或解析失败");
        }
    }
}
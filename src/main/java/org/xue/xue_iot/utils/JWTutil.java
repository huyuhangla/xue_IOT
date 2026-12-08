package org.xue.xue_iot.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
public class JWTutil {

    private static String key;

    @Value("${jwt.secret}")
    public void setKey(String secret) {
        if (secret == null || secret.trim().isEmpty()) {
            throw new IllegalStateException("jwt.secret 未配置，请在项目根目录 .env 文件中设置 JWT_SECRET");
        }
        JWTutil.key = secret;
    }

    public static String getToken(Map<String,Object> claims){
        /*System.out.println(JWT.create()
                .withClaim("user", claims)
                .withExpiresAt(new Date(System.currentTimeMillis()+7*24*60*60*1000))  //过期时间为7天
                .sign(Algorithm.HMAC256(KEY)));*/
        return JWT.create()
                .withClaim("user", claims)
                .withExpiresAt(new Date(System.currentTimeMillis()+7*24*60*60*1000))  //过期时间为7天
                .sign(Algorithm.HMAC256(key));
    }
    public static Map<String,Object> parseTokenFromHeader(String authorizationHeader){
        if (authorizationHeader == null || authorizationHeader.trim().isEmpty()) {
            throw new IllegalArgumentException("缺少 Authorization 请求头");
        }
        String rawToken;
        if(authorizationHeader.startsWith("Bearer ")){
            rawToken = authorizationHeader.substring(7);
        }
        else{
            rawToken = authorizationHeader;
        }
        return parseToken(rawToken);
    }
    public static Map<String,Object> parseToken(String token){
        JWTVerifier verifier = JWT.require(Algorithm.HMAC256(key)).build();
        DecodedJWT jwt = verifier.verify(token);
        return jwt.getClaim("user").asMap();
    }
}

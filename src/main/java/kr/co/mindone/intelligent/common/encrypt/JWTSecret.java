package kr.co.mindone.intelligent.common.encrypt;

import com.google.gson.Gson;
import io.jsonwebtoken.*;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Date;
@Slf4j
@Component
public class JWTSecret {

    KeyPair keyPair;
    Key publicKey;
    Key privateKey;

    public JWTSecret(){
        try {
            keyPair = KeyPairGenerator.getInstance(SignatureAlgorithm.RS256.getFamilyName()).genKeyPair();
            publicKey = keyPair.getPublic();
            privateKey = keyPair.getPrivate();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public String makeJwtToken(UserInfo userInfo) {
        Date now = new Date();
        //헤더의 타입(type)을 지정할 수 있습니다. jwt를 사용하기 때문에 Header.JWT_TYPE로 사용해줍니다.
        //등록된 클레임 중, 토큰 발급자(iss)를 설정할 수 있습니다.
        //등록된 클레임 중, 발급 시간(iat)를 설정할 수 있습니다. Date 타입만 추가가 가능합니다.
        //등록된 클레임 중, 만료 시간(exp)을 설정할 수 있습니다. 마찬가지로 Date 타입만 추가가 가능합니다.
        //비공개 클레임을 설정할 수 있습니다. (key-value)
        //해싱 알고리즘과 시크릿 키를 설정할 수 있습니다.
        return Jwts.builder()
                .setHeaderParam(Header.TYPE, Header.JWT_TYPE) // (1)
                .setIssuer("") // (2)
                .setIssuedAt(now) // (3)
                .setExpiration(new Date(now.getTime() + Duration.ofMinutes(30).toMillis())) // (4)
                .claim("user_id", userInfo.user_id) // (5)
                .claim("auth_cd", userInfo.auth_cd)
                .signWith(privateKey, SignatureAlgorithm.RS256) // (6)
                .compact();
    }
    //헤더가 'Bearer'로 시작하는지 검사합니다.
    //'Bearer'을 제외한 문자열만 반환해주도록 처리해줍니다.
    //시크릿 키를 넣어주어 토큰을 해석할 수 있습니다.
    //해석할 토큰을 문자열(String) 형태로 넣어줍니다.
    public void parseJwtToken(String authorizationHeader) throws JwtException{
        validationAuthorizationHeader(authorizationHeader); // (1)
        String token = extractToken(authorizationHeader); // (2)
//        log.info("token : "+token);
        String[] tokens = token.split("\\.");
//        log.info("token : "+tokens[0]);
//        log.info("token : "+tokens[1]);
//        log.info("token : "+ new String(Base64.getUrlDecoder().decode(tokens[0])));
//        log.info("token : "+new String(Base64.getUrlDecoder().decode(tokens[1])));
//        log.info("token : "+new String(Base64.getUrlDecoder().decode(tokens[2])));
        Jwt jwt = Jwts.parserBuilder()
            .setSigningKey(publicKey) // (3)
                .build().
                parse(token);
        log.debug("isSign : "+new Gson().toJson(jwt.getBody()));
    }


    private void validationAuthorizationHeader(String header) {
        if (header == null || !header.startsWith("Bearer ")) {
            throw new JwtException("header is null");
        }
    }

    private String extractToken(String authorizationHeader) {
        return authorizationHeader.substring("Bearer ".length());
    }
}

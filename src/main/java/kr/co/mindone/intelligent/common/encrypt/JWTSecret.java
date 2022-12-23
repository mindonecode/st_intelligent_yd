package kr.co.mindone.intelligent.common.encrypt;

import com.google.gson.Gson;
import io.jsonwebtoken.*;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.charset.Charset;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
@Slf4j
@Component
public class JWTSecret {
    private static final int MINUTES = 24*60*60*1000;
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

    /**
     * 토큰을 생성하는 함수
     * @param userInfo
     * jwt 에 포함될 데이터 id 및 auth 코드 값을 입력 할 userInfo
     * @return
     * 생성된 토큰.
     */
    public String makeJwtToken(UserInfo userInfo) {
        Date now = new Date();
        //헤더의 타입(type)을 지정할 수 있습니다. jwt를 사용하기 때문에 Header.JWT_TYPE로 사용해줍니다.
        //등록된 클레임 중, 토큰 발급자(iss)를 설정할 수 있습니다.
        //등록된 클레임 중, 발급 시간(iat)를 설정할 수 있습니다. Date 타입만 추가가 가능합니다.
        //등록된 클레임 중, 만료 시간(exp)을 설정할 수 있습니다. 마찬가지로 Date 타입만 추가가 가능합니다.
        //비공개 클레임을 설정할 수 있습니다. (key-value)
        //해싱 알고리즘과 시크릿 키를 설정할 수 있습니다.
        Date expireDate = new Date(now.getTime() + MINUTES);
        log.debug("now "+now.toString());
        log.debug("expire "+expireDate.toString());
        return Jwts.builder()
                .setHeaderParam(Header.TYPE, Header.JWT_TYPE) // (1)
                .setIssuer("") // (2)
                .setIssuedAt(now) // (3)
                .setExpiration(expireDate) // (4)
                .claim("user_id", userInfo.user_id) // (5)
                .claim("auth_cd", userInfo.auth_cd)
                .claim("user_name", userInfo.user_name)
                .signWith(privateKey, SignatureAlgorithm.RS256) // (6)
                .compact();
    }

    /**
     * 토큰을 서명값이 정상인지 확인해주는 함수.
     * @param authorizationHeader
     * authorization 받아서 그대로 전달된 값
     * @throws JwtException
     * 파싱 중 오류가 발생시 error handle 로 전달.
     */
    public void parseJwtToken(String authorizationHeader){
        log.debug("authorizationHeader : "+authorizationHeader);
        validationAuthorizationHeader(authorizationHeader); // (1)
        String token = extractToken(authorizationHeader); // (2)

        Jwt jwt = Jwts.parserBuilder()
                .setSigningKey(publicKey) // (3)
                .build()
                .parse(token);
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

    /**
     * 토큰이 만료되기 전에 초기화 시켜주는 작업.
     * @param token
     * 기존 토큰
     * @return
     * 초기화되어 새로운 토큰으로 발급.
     */
    public String refreshToken(String token){
        parseJwtToken(token);
        String[] tokens = token.split("\\.");
        UserInfo userInfo = new Gson().fromJson(new String(Base64.getUrlDecoder().decode(tokens[1]), Charset.defaultCharset()), UserInfo.class);
        return makeJwtToken(userInfo);
    }

    /**
     * 토큰에 해당하는 유저 정보 가지고 오는 함수
     * @param token 토큰 정보
     * @return
     * 유저의 auth_cd, user_id 를 반환.
     */
    public UserInfo getUserInfoFromToken(String token){
        String[] tokens = token.split("\\.");
        if(tokens.length==3) {
            return new Gson().fromJson(new String(Base64.getUrlDecoder().decode(tokens[1]), Charset.defaultCharset()), UserInfo.class);
        }else{
            return null;
        }
    }
}

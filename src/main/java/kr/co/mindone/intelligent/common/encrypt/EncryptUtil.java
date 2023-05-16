package kr.co.mindone.intelligent.common.encrypt;

import lombok.extern.slf4j.Slf4j;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

@Slf4j
public class EncryptUtil {
    /**
     * 비밀번호를 SHA256 방식으로 암호화한다.
     *
     * @param password 비밀번호
     * @return 비밀번호 문자열
     */
    public static String encryptSHA256 (String password, String salt) {
        String result = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] digit = Base64.getUrlDecoder().decode(salt);
            // 초기화
            messageDigest.reset();
            // 비밀번호 입력
            messageDigest.update(digit);
            byte[] stringBytes = messageDigest.digest(password.getBytes(Charset.defaultCharset()));

            StringBuilder sb = new StringBuilder();
            for (byte stringByte : stringBytes) {
                sb.append(Integer.toString((stringByte & 0xff) + 0x100, 16).substring(1));
            }
            result = sb.toString();
        } catch (NoSuchAlgorithmException e) {
            System.out.println("No Such Algorithm!");
        }
        return result;
    }

    /**
     * salt Key 생성
     * @return saltKey
     */
    public static String getSalt() {
        String result = "";
        try {
            SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
            byte[] salt = new byte[16];
            sr.nextBytes(salt);
            result = Base64.getUrlEncoder().encodeToString(salt);
        } catch (NoSuchAlgorithmException e) {
            System.out.println("No Such Algorithm!");
        }
        return result;
    }
}

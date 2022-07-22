package kr.co.mindone.intelligent.exception.aop;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.attribute.UserPrincipalNotFoundException;

@RestControllerAdvice
@Slf4j
public class ErrorHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String exception(final Exception e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<Object> jwtException(final JwtException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(e.getMessage());
    }
    @ExceptionHandler(PasswordIncorrectException.class)
    public ResponseEntity<Object> passwordException(final PasswordIncorrectException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(e.getMessage());
    }
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Object> expiredJwtException(final ExpiredJwtException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.GONE)
                .body(e.getMessage());
    }

    @ExceptionHandler(UserPrincipalNotFoundException.class)
    public ResponseEntity<Object> userDoesNotFoundException(final UserPrincipalNotFoundException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ResponseMessage.USER_NOT_EXIST+" "+e.getName()+" ");
    }
    @ExceptionHandler(AlreadyUserException.class)
    public ResponseEntity<Object> AlreadyUserHadException(final AlreadyUserException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }
}

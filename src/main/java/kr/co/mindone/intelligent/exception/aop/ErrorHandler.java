package kr.co.mindone.intelligent.exception.aop;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.sql.SQLException;

@RestControllerAdvice
@Slf4j
public class ErrorHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exception(final Exception e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(JwtException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String jwtException(final JwtException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(PasswordIncorrectException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String passwordException(final PasswordIncorrectException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(SQLException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String sqlException(final SQLException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(ExpiredJwtException.class)
    @ResponseStatus(HttpStatus.GONE)
    public String expiredJwtException(final ExpiredJwtException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }

    @ExceptionHandler(UserPrincipalNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String userDoesNotFoundException(final UserPrincipalNotFoundException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseMessage.USER_NOT_EXIST+" "+e.getName();
    }
    @ExceptionHandler(AlreadyUserException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String AlreadyUserHadException(final AlreadyUserException e, HttpServletRequest request) {
//        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
}

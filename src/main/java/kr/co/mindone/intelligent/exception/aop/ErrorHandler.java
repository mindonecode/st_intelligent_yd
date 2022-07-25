package kr.co.mindone.intelligent.exception.aop;

import io.jsonwebtoken.JwtException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.exception.exception.JWTExpireException;
import kr.co.mindone.intelligent.exception.service.ErrHistService;
import kr.co.mindone.intelligent.exception.vo.ErrorHIst;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.sql.SQLException;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@RestControllerAdvice
@Slf4j
public class ErrorHandler {
    @Autowired
    ErrHistService errHistService;
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exception(final Exception e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(JwtException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String jwtException(final JwtException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(SQLException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String sqlException(final SQLException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }
    @ExceptionHandler(JWTExpireException.class)
    @ResponseStatus(HttpStatus.GONE)
    public String expiredJwtException(final JWTExpireException e, HttpServletRequest request) {//filter에서는 여기서 동작.
        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return e.getMessage();
    }

    private void setErrHist(String message, HttpServletRequest request) {
        ErrorHIst hist = new ErrorHIst();
        hist.err_ctnt = message;
        hist.err_url = request.getRequestURI();
        errHistService.saveErrHist(request.getHeader(AUTHORIZATION), hist);
    }

    @ExceptionHandler(UserPrincipalNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String userDoesNotFoundException(final UserPrincipalNotFoundException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
        log.error(e.getMessage());
        e.printStackTrace();
        return ResponseMessage.USER_NOT_EXIST+" "+e.getName();
    }
}

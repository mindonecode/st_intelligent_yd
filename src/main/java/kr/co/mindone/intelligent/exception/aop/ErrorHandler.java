package kr.co.mindone.intelligent.exception.aop;

import io.jsonwebtoken.JwtException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.ExcelException;
import kr.co.mindone.intelligent.exception.exception.JWTExpireException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import kr.co.mindone.intelligent.exception.service.ErrHistService;
import kr.co.mindone.intelligent.exception.vo.ErrorHIst;
import kr.co.mindone.intelligent.manage.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.PermissionDeniedDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    @Autowired
    EmailService emailService;
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exception(final Exception e, HttpServletRequest request) {
        setErrHist("Exception", request);
//        log.error(e.getMess거age());
        sendEmail("INTERNAL_SERVER_ERROR", e.getMessage());
//        e.printStackTrace();
        return "";
    }
    @ExceptionHandler(JwtException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String jwtException(final JwtException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
//        log.error(e.getMessage());
//        e.printStackTrace();
        return e.getClass().getSimpleName();
    }
    @ExceptionHandler(AlreadyUserException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String alreadyUserException(final AlreadyUserException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
//        log.error(e.getMessage());
//        e.printStackTrace();
        return "too_many_hist";
    }
    @ExceptionHandler(SQLException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String sqlException(final SQLException e, HttpServletRequest request) {
        setErrHist("SQLException", request);
//        log.error(e.getMessage());
        sendEmail("SERVICE_UNAVAILABLE", e.getMessage());
//        e.printStackTrace();
        return "";
    }
    @ExceptionHandler(JWTExpireException.class)
    @ResponseStatus(HttpStatus.GONE)
    public String expiredJwtException(final JWTExpireException e, HttpServletRequest request) {
        setErrHist(e, request);
//        log.error(e.getMessage());
//        e.printStackTrace();
        return e.getClass().getSimpleName();
    }
    @ExceptionHandler(PermissionDeniedDataAccessException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String permissionDeniedException(final PermissionDeniedDataAccessException e, HttpServletRequest request) {
        setErrHist(e.getMessage(), request);
//        log.error(e.getMessage());
        sendEmail("FORBIDDEN", e.getMessage());
//        e.printStackTrace();
        return e.getClass().getSimpleName();
    }

    private void setErrHist(String message, HttpServletRequest request) {
        ErrorHIst hist = new ErrorHIst();
        hist.err_ctnt = message;
        hist.err_url = request.getRequestURI();
        String token = request.getHeader(AUTHORIZATION);
        if(token !=null){
            errHistService.saveErrHist(token, hist);
        }else{
            errHistService.saveErrHist(hist);
        }
    }
    private void setErrHist(Exception e, HttpServletRequest request) {
        ErrorHIst hist = new ErrorHIst();
        hist.err_ctnt = e.getMessage();
        hist.err_url = request.getRequestURI();
        if(e instanceof PasswordIncorrectException) {
            hist.user_id = ((PasswordIncorrectException) e).getName();
        }else if(e instanceof UserPrincipalNotFoundException){
            hist.user_id = ((UserPrincipalNotFoundException) e).getName();
        }
        errHistService.saveErrHist(hist);
    }
    @ExceptionHandler(UserPrincipalNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String userDoesNotFoundException(final UserPrincipalNotFoundException e, HttpServletRequest request) {
        setErrHist("UserPrincipalNotFoundException", request);
//        log.error(e.getMessage());
//        e.printStackTrace();
        return UserPrincipalNotFoundException.class.getSimpleName();
    }
    @ExceptionHandler(PasswordIncorrectException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String passwordException(final PasswordIncorrectException e, HttpServletRequest request) {
        setErrHist(e, request);
//        log.error(e.getMessage());
//        e.printStackTrace();
        return e.getMsg();
    }
    @ExceptionHandler(ExcelException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String excelException(final ExcelException e, HttpServletRequest request) {
        setErrHist(e, request);
        log.error(e.getMessage());
//        e.printStackTrace();
        return e.getMsg();
    }
    public void sendEmail(String subject, String messageText) {
        String recipient = "mindone2001@gmail.com";
        try {
            emailService.sendEmail(recipient, subject, messageText);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

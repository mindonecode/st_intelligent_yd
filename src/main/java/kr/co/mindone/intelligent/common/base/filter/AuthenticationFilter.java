package kr.co.mindone.intelligent.common.base.filter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.SignatureException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.exception.exception.JWTExpireException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.springframework.web.bind.annotation.RequestMethod.OPTIONS;


@Slf4j
@Component
public class AuthenticationFilter extends OncePerRequestFilter{
	@Autowired
	JWTSecret secret;
	@Autowired
	@Qualifier("handlerExceptionResolver")
	private HandlerExceptionResolver resolver;//에러 핸들링 호출

	@Override
	protected void doFilterInternal(HttpServletRequest req, @NonNull HttpServletResponse res, @NonNull FilterChain chain) throws ServletException, IOException {
//		log.debug("doFilterInternal : "+req.getMethod());
		if(req.getMethod().equals(OPTIONS.name())){
//			log.debug(req.getServletPath());
			chain.doFilter(req, res);
			return;
		}
		if(req.getServletPath().equals("/user/login")
		|| req.getServletPath().startsWith("/swagger")
		|| req.getServletPath().startsWith("/user/register")
		|| req.getServletPath().startsWith("/opti/postHmiSample")
		|| req.getServletPath().startsWith("/opti/updateDeniphoMonth")
		|| req.getServletPath().startsWith("/opti/postOptiHmiSample")
		|| req.getServletPath().startsWith("/mon/setTmsInfo")
		|| req.getServletPath().startsWith("/mon/setMonInflow")
		|| req.getServletPath().startsWith("/mon/setExcelRainFall")
		||req.getServletPath().endsWith("ico")
		||req.getServletPath().startsWith("/v2")){
			chain.doFilter(req, res);
			return;
		}
		try{
			String token = req.getHeader(HttpHeaders.AUTHORIZATION);
			secret.parseJwtToken(token);
			chain.doFilter(req, res);
		} catch (SignatureException e) {
//			log.error("SignatureException : " +e.getMessage());
			resolver.resolveException(req, res, null, new JwtException(ResponseMessage.UNAUTHORIZED));
		} catch (ExpiredJwtException ej){
//			log.error("ExpiredJwtException : " +ej.getMessage());
//			ej.printStackTrace();
			resolver.resolveException(req, res, null, new JWTExpireException(ej.getMessage() + "\n"+ResponseMessage.EXPIRED_TOKEN));
		} catch (JwtException je){
//			log.error("JwtException : " +je.getMessage());
			resolver.resolveException(req, res, null, new JwtException(je.getMessage() + "\n"+ResponseMessage.UNAUTHORIZED));
		}
//		log.debug("doFilter done");
	}

}

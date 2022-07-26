package kr.co.mindone.intelligent.common.config.filter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.SignatureException;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.exception.exception.JWTExpireException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Component
@Slf4j
public class AuthenticationFilter implements Filter {
	@Autowired
	JWTSecret secret;

	@Autowired
	@Qualifier("handlerExceptionResolver")
	private HandlerExceptionResolver resolver;//에러 핸들링 호출

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		Filter.super.init(filterConfig);
		log.debug("init");
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
		HttpServletRequest req = (HttpServletRequest) request;
		log.debug("doFilter start AUTHORIZATION : "+req.getHeader(AUTHORIZATION));
		log.info("doFilter start : "+req.getServletPath());
		log.debug("doFilter start : "+req.getContentType());
//			chain.doFilter(request, response);
		if(req.getServletPath().equals("/user/login")
				|| req.getServletPath().startsWith("/swagger")
				|| req.getServletPath().startsWith("/user/register")
				||req.getServletPath().endsWith("ico")
				||req.getServletPath().startsWith("/v2")){
			chain.doFilter(request, response);
			return;
		}
		try{
			String token = req.getHeader(AUTHORIZATION);
			secret.parseJwtToken(token);
			chain.doFilter(request, response);
		} catch (SignatureException e) {
			log.error("SignatureException : " +e.getMessage());
			resolver.resolveException(req, (HttpServletResponse) response, null, new JwtException(ResponseMessage.UNAUTHORIZED));
		} catch (ExpiredJwtException ej){
			log.error("ExpiredJwtException : " +ej.getMessage());
			resolver.resolveException(req, (HttpServletResponse) response, null, new JWTExpireException(ej.getMessage() + "\n"+ResponseMessage.EXPIRED_TOKEN));
		} catch (JwtException je){
			log.error("JwtException : " +je.getMessage());
			resolver.resolveException(req, (HttpServletResponse) response, null, new JwtException(je.getMessage() + "\n"+ResponseMessage.UNAUTHORIZED));
		}
		log.debug("doFilter done");
	}

	@Override
	public void destroy() {
		Filter.super.destroy();
		log.debug("destroy");
	}
}

package kr.co.mindone.intelligent.exception.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.GONE)
public class JWTExpireException extends Exception {
	private final String message;
	public JWTExpireException(String message) {
		this.message = message;
	}
	public String getMessage() {
		return message;
	}
}

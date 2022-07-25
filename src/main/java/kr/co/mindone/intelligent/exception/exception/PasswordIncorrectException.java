package kr.co.mindone.intelligent.exception.exception;

import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class PasswordIncorrectException extends Exception{

	@Override
	public String getMessage() {
		return ResponseMessage.PASSWORD_NOT_CORRECT;
	}

}

package kr.co.mindone.intelligent.exception.exception;

import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import lombok.Getter;

@Getter
public class PasswordIncorrectException extends Exception{
	private final String name;
	public PasswordIncorrectException(String name){
		super();
		this.name = name;
	}
	@Override
	public String getMessage() {
		return ResponseMessage.PASSWORD_NOT_CORRECT;
	}

}

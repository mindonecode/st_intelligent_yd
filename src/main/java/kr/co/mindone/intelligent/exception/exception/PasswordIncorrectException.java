package kr.co.mindone.intelligent.exception.exception;

import kr.co.mindone.intelligent.common.config.response.ResponseMessage;

public class PasswordIncorrectException extends Exception{

	@Override
	public String getMessage() {
		return ResponseMessage.PASSWORD_NOT_CORRECT;
	}

}

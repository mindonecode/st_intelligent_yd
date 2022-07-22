package kr.co.mindone.intelligent.exception.exception;

import kr.co.mindone.intelligent.common.config.response.ResponseMessage;

public class AlreadyUserException extends Exception {
	private final String id;

	public AlreadyUserException(String user_id) {
		id = user_id;
	}

	@Override
	public String getMessage() {
		return ResponseMessage.USER_HAD+"(user id : "+id+")";
	}
}

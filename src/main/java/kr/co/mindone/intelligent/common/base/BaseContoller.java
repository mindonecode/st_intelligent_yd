package kr.co.mindone.intelligent.common.base;

import kr.co.mindone.intelligent.common.config.response.ResponseObject;

import java.util.List;

public abstract class BaseContoller {
	protected <T> ResponseObject<T> makeSuccessObj(String message, T data){
		ResponseObject<T> responseObject = new ResponseObject<>();
		responseObject.setCode(200);
		responseObject.setMessage(message);
		responseObject.setData(data);
		return responseObject;
	}
}

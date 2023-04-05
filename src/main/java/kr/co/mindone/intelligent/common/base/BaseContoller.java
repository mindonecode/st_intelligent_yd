package kr.co.mindone.intelligent.common.base;

import kr.co.mindone.intelligent.common.config.response.ResponseObject;

public abstract class BaseContoller {
	public final static String file = "file";
	public final static String multiFile = "multipart/form-data";
	protected <T> ResponseObject<T> makeSuccessObj(String message, T data){
		ResponseObject<T> responseObject = new ResponseObject<>();
		responseObject.setCode(200);
		responseObject.setMessage(message);
		responseObject.setData(data);
		return responseObject;
	}

}

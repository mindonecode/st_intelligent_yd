package kr.co.mindone.intelligent.common.base;

import kr.co.mindone.intelligent.common.config.response.ResponseObject;

import java.util.List;

public abstract class BaseContoller {
	protected ResponseObject makeSuccessObj(String message, Object data){
		ResponseObject responseObject = new ResponseObject();
		responseObject.setCode(200);
		responseObject.setMessage(message);
		responseObject.setData(data);
		return responseObject;
	}
}

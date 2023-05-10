package kr.co.mindone.intelligent.exception.exception;

public class ExcelException extends IllegalAccessException{
	public String msg;
	public ExcelException(String msg){
		super();
		this.msg = msg;
	}

	@Override
	public String getMessage(){
		return msg;
	}

}

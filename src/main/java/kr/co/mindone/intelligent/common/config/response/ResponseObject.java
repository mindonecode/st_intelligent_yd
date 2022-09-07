package kr.co.mindone.intelligent.common.config.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 정상 응답시 
 * 데이터 및 코드, 메시지 송출 객체 
 * @author sjoh@mind-one.co.kr
 */
@Setter
@Getter
public class ResponseObject<O> {
	private int code;
	private String message;
	private O data;
}

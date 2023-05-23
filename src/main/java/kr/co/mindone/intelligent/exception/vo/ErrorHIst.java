package kr.co.mindone.intelligent.exception.vo;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ErrorHIst {
	private int hist_id;
	private String user_id, err_ctnt, err_url;
}

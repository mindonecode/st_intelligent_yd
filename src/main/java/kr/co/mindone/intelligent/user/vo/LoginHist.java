package kr.co.mindone.intelligent.user.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@ApiModel(value = "로그인 이력", description = "syst_mngm_lgn_hist Domain Class")
public class LoginHist {
	@ApiModelProperty(value = "로그인 이력 아이디")
	public int syst_mngm_hist_id;
	@ApiModelProperty(value = "사용아 아이디")
	@Getter
	@Setter
	private String user_id;
	@ApiModelProperty(value = "로그인 아이피")
	@Getter
	@Setter
	private String login_ip;
	@ApiModelProperty(value = "로그인 날짜")
	public Date login_dt;
	@ApiModelProperty(value = "로그아웃 날짜")
	public Date logout_dt;
}

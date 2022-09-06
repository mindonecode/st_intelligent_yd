package kr.co.mindone.intelligent.user.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.sql.Timestamp;
import java.util.Date;

@ApiModel(value = "권한 정보", description = "syst_mngm_auth_info Domain Class")
public class AuthInfo {
	@ApiModelProperty(value = "권한 코드")
	public String auth_cd;
	@ApiModelProperty(value = "권한명")
	public String auth_nm;
	@ApiModelProperty(value = "사용여부")
	public String use_yn;
	@ApiModelProperty(value = "생성자")
	public String regt_id;
	@ApiModelProperty(value = "수정자")
	public String updt_id;
	@ApiModelProperty(value = "생성일")
	public Date regt_dt;
	@ApiModelProperty(value = "수정일")
	public Date updt_dt;
}

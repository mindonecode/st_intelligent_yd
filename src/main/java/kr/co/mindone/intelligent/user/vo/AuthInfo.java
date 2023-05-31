package kr.co.mindone.intelligent.user.vo;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@ApiModel(value = "권한 정보", description = "syst_mngm_auth_info Domain Class")
public class AuthInfo {
	@ApiModelProperty(value = "권한 코드")
	private String auth_cd;
	@ApiModelProperty(value = "권한명")
	private String auth_nm;
	@ApiModelProperty(value = "사용여부")
	private String use_yn;
	@ApiModelProperty(value = "생성자")
	private String regt_id;
	@ApiModelProperty(value = "수정자")
	private String updt_id;
	@SuppressFBWarnings("EI_EXPOSE_REP")
	@ApiModelProperty(value = "생성일")
	private Date regt_dt;
	@SuppressFBWarnings("EI_EXPOSE_REP")
	@ApiModelProperty(value = "수정일")
	private Date updt_dt;
}

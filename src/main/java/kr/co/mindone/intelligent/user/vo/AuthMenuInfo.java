package kr.co.mindone.intelligent.user.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@ApiModel(value = "권한 메뉴 정보", description = "syst_mngm_auth_menu_info Domain Class")
public class AuthMenuInfo {

	public enum PERMISSION {
		GRANT("y"), DENIED("n");
		private final String grant;
		PERMISSION(String grant) {
			this.grant = grant;
		}

		@Override
		public String toString() {
			return this.grant;
		}
	}
	@ApiModelProperty(value = "권한 코드")
	public String auth_cd;
	@ApiModelProperty(value = "메뉴 코드")
	public String menu_cd;
	@ApiModelProperty(value = "조회 가능 여부")
	public String select_yn;
	@ApiModelProperty(value = "등록 가능 여부")
	public String insert_yn;
	@ApiModelProperty(value = "수정 가능 여부")
	public String update_yn;
	@ApiModelProperty(value = "삭제 가능 여부")
	public String delete_yn;
	@ApiModelProperty(value = "생성자")
	@Getter
	@Setter
	private String regt_id;
	@ApiModelProperty(value = "수정자")
	@Getter
	@Setter
	private String updt_id;
	@ApiModelProperty(value = "생성일")
	public Date regt_dt;
	@ApiModelProperty(value = "수정일")
	public Date updt_dt;
}

package kr.co.mindone.intelligent.user.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "사용자 정보", description = "syst_mngm_user_info Domain Class")
public class UserInfo {
    @ApiModelProperty(value = "사용자 아이디")
    public String user_id;
    @ApiModelProperty(value = "사용자 비밀번호")
    public String user_pwd;
    @ApiModelProperty(value = "사용자명")
    public String user_name;
    @ApiModelProperty(value = "권한 코드")
    public String auth_cd;
    @ApiModelProperty(value = "salt key")
    public String salt_key;
    @ApiModelProperty(value = "전화번호")
    public String tel;
    @ApiModelProperty(value = "핸드폰 번호")
    public String hp;
    @ApiModelProperty(value = "이메일")
    public String email;
    @ApiModelProperty(value = "시설코드")
    public String mng_fclty_cd;
    @ApiModelProperty(value = "로그인 아이피")
    public String login_ip;
    @ApiModelProperty(value = "생성자")
    public String regt_id;
    @ApiModelProperty(value = "수정자")
    public String updt_id;
    @ApiModelProperty(value = "생성일")
    public String regt_dt;
    @ApiModelProperty(value = "수정일")
    public String updt_dt;
    @ApiModelProperty(value = "최근 시도 일시")
    public Date last_try_dtm;
    @ApiModelProperty(value = "로그인 일시")
    public Date login_dtm;
}


package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "메뉴정보", description = "syst_mngm_menu_info Domain Class")
public class MenuVo {
    @ApiModelProperty(value = "메뉴 코드")
    public String menu_cd;
    @ApiModelProperty(value = "메뉴명")
    public String menu_nm;
    @ApiModelProperty(value = "프로그램 코드")
    public String progm_cd;
    @ApiModelProperty(value = "프로그램명")
    public String progm_nm;
    @ApiModelProperty(value = "url")
    public String progm_url;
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

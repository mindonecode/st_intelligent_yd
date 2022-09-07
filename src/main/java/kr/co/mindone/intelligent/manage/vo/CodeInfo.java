package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "코드 정보", description = "syst_mngm_cmmn_info Domain Class")
public class CodeInfo {
    @ApiModelProperty(value = "공통코드")
    public String cmmn_cd;
    @ApiModelProperty(value = "공통코드명")
    public String cmmn_cd_nm;
    @ApiModelProperty(value = "그룹코드")
    public String  grp_cd;
    @ApiModelProperty(value = "그룹코드명")
    public String grp_cd_nm;
    @ApiModelProperty(value = "사용 여부")
    public String use_yn;
    @ApiModelProperty(value = "표시 여부")
    public String dsply_yn;
    @ApiModelProperty(value = "생성자")
    public String regt_id;
    @ApiModelProperty(value = "수정자")
    public String updt_id;
    @ApiModelProperty(value = "비고")
    public String remark;
    @ApiModelProperty(value = "정렬 순서")
    public int sort_ordr;
    @ApiModelProperty(value = "생성일")
    public Date regt_dt;
    @ApiModelProperty(value = "수정일")
    public Date updt_dt;
}

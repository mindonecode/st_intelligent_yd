package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.manage.vo.CodeInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CodeMapper {
    List<CodeInfo> getCommonCode();
    List<CodeInfo> getDetailCommonCode(String grp_cd);
    void setCommonCode(CodeInfo codeInfo);
    void setGroupCommonCode(CodeInfo codeInfo);
    int deleteCommonCode(CodeInfo codeInfo);
    int deleteDetailCommonCode(CodeInfo codeInfo);

}

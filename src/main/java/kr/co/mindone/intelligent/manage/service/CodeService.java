package kr.co.mindone.intelligent.manage.service;


import kr.co.mindone.intelligent.manage.mapper.CodeMapper;
import kr.co.mindone.intelligent.manage.vo.CodeInfo;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
@Service
@Slf4j
@AllArgsConstructor
public class CodeService {
    CodeMapper codeMapper;

    public List<CodeInfo> getCommonCode() {
        return codeMapper.getCommonCode();
    }

    public List<CodeInfo> getDetailCommonCode() {
        return codeMapper.getDetailCommonCode();
    }

    public void setCommonCode(CodeInfo codeInfo) {
        codeMapper.setCommonCode(codeInfo);
    }

    public void setGroupCommonCode(CodeInfo codeInfo) {
        codeMapper.setGroupCommonCode(codeInfo);
    }

    public int deleteCommonCode(CodeInfo codeInfo) {
        return codeMapper.deleteCommonCode(codeInfo);
    }

    public int deleteDetailCommonCode(CodeInfo codeInfo) {
        return codeMapper.deleteDetailCommonCode(codeInfo);
    }

}

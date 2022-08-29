package kr.co.mindone.intelligent.user.service;

import kr.co.mindone.intelligent.user.mapper.LoginHistMapper;
import kr.co.mindone.intelligent.user.vo.LoginHist;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class LoginHistService {
    LoginHistMapper loginHistMapper;

    public List<LoginHist> getLoginHistList() {
        List<LoginHist> list = loginHistMapper.getLoginHistList();
        return list;
    }
}

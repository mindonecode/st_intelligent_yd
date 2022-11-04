package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.manage.mapper.FcltyMapper;
import kr.co.mindone.intelligent.manage.vo.FcltyVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class FcltyService {
    FcltyMapper fcltyMapper;

    public List<FcltyVo> getFcltyHistory(String select_time, String fclty_name) { return fcltyMapper.getFcltyHistory(select_time, fclty_name); }


}

package kr.co.mindone.intelligent.prediction.service;


import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;

@Service
@Slf4j
public class PreInflowService extends BaseService {
    @Autowired
    PreInflowMapper preInflowMapper;

    public List<PreInflowVO> getInflowAll(String startDate, String endDate, String flag) throws ParseException {
        return preInflowMapper.getInflowAll(mapMaker(startDate, endDate, flag));
    }
}

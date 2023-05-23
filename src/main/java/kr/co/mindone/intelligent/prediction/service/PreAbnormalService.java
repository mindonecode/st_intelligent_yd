package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreAbnormalMapper;
import kr.co.mindone.intelligent.prediction.vo.PreAbnormal;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PreAbnormalService {
    @Autowired
    PreAbnormalMapper preAbnormalMapper;

    public List<PreAbnormal> lastAbnormalDetect(String select_date) {
        return preAbnormalMapper.lastAbnormalDetect(select_date);
    }

    public void setAbnormalData(PreAbnormal preAbnormal) {
        preAbnormalMapper.setAbnormalData(preAbnormal);
    }
}

package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreSettlingMapper;
import kr.co.mindone.intelligent.prediction.vo.PreSettling;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PreSettlingService {
    @Autowired
    PreSettlingMapper preSettlingMapper;

    public List<PreSettling> getSettlingData(String select_date) {
        return preSettlingMapper.getSettlingData(select_date);
    }

    public void setSettlingData(PreSettling preSettling) {
        preSettlingMapper.setSettlingData(preSettling);
    }

    public List<PreSettling> settlingFind(String startDate, String endDate, String orderParam) {
        return preSettlingMapper.settlingFind(startDate, endDate, orderParam);
    }
}

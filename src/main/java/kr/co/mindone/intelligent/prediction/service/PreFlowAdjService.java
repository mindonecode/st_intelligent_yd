package kr.co.mindone.intelligent.prediction.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.prediction.mapper.PreFlowAdjMapper;
import kr.co.mindone.intelligent.prediction.vo.PreFlowAdjVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class PreFlowAdjService {
    @Autowired
    PreFlowAdjMapper preFlowAdjMapper;

    public List<PreFlowAdjVO> getFlowAdj(String time) throws ParseException {
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        return preFlowAdjMapper.getFlowAdj(date);}
    public int setFlowAdj(PreFlowAdjVO preFlowAdjVO) {return preFlowAdjMapper.setFlowAdj(preFlowAdjVO);}
    }


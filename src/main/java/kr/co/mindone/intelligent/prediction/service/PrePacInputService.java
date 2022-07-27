package kr.co.mindone.intelligent.prediction.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import kr.co.mindone.intelligent.prediction.mapper.PrePacInputMapper;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import kr.co.mindone.intelligent.prediction.vo.PrePacInputVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PrePacInputService {
    PrePacInputMapper prePacinputMapper;

    public List<PrePacInputVO> getPacInput(String time) throws ParseException {
        //log.debug("service time" + time);
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        return prePacinputMapper.getPacInput(date);}
    public int setPacInput(PrePacInputVO prePacInputVO)  {
        return prePacinputMapper.setPacInput(prePacInputVO);
    }
}

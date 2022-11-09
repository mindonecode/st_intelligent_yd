package kr.co.mindone.intelligent.prediction.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.prediction.mapper.PreAnlyTagMapper;
import kr.co.mindone.intelligent.prediction.vo.PreAnlyTagVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PreAnlyTagService {
    PreAnlyTagMapper preAnlyTagMapper;

    public List<PreAnlyTagVo> getPreAnlyTag(String time, String flag) throws ParseException {
        //log.debug("service time" + time);
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("time", date);
        hashMap.put("flag", flag);
        return preAnlyTagMapper.getPreAnlyTag(hashMap);
    }
}

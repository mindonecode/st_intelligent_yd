package kr.co.mindone.intelligent.prediction.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.prediction.mapper.PreAnlyTagMapper;
import kr.co.mindone.intelligent.prediction.vo.PreAnlyTagVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.*;

@Service
@Slf4j
@AllArgsConstructor
public class PreAnlyTagService {
    PreAnlyTagMapper preAnlyTagMapper;
    public List<HashMap<String, Object>> getInflPreWithCurData(String time)throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getInflPreWithCurData(hashMap);
    }
    public List<HashMap<String, Object>> getDivPreWithCurData(String time)throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getDivPreWithCurData(hashMap);
    }
    private HashMap<String, Object> mappingTime(String time) throws ParseException {
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        HashMap<String, Object> hashMap = new HashMap<>();
        Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR)-36);
        hashMap.put("startTime", calendar.getTime());
        hashMap.put("endTime", date);
        hashMap.put("flag1", "cur");
        hashMap.put("flag2", "pre");
        return hashMap;
    }

    public List<PreAnlyTagVo> getPreAnlyTag(String time, String flag) throws ParseException {
        //log.debug("service time" + time);
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("time", date);
        hashMap.put("flag", flag);
        return preAnlyTagMapper.getPreAnlyTag(hashMap);
    }
    public List<HashMap<String, Object>> getVolPreWithCurData(String time)throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getVolPreWithCurData(hashMap);
    }

    public List<HashMap<String, Object>> getSlgPreWithCurData(String time) throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getSlgPreWithCurData(hashMap);
    }
    public List<HashMap<String, Object>> getPacPreWithCurData(String time) throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getPacPreWithCurData(hashMap);
    }
    public List<HashMap<String, Object>> getFlwPreWithCurData(String time) throws ParseException {
        HashMap<String, Object> hashMap = mappingTime(time);
        return preAnlyTagMapper.getFlwPreWithCurData(hashMap);
    }
}

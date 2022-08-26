package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.GisMapper;
import kr.co.mindone.intelligent.monitoring.vo.GisManholeVo;
import kr.co.mindone.intelligent.monitoring.vo.MonSettlingTankVo;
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
public class GisService {

    GisMapper gisMapper;

    public List<GisManholeVo> gisManhole() {
        return gisMapper.gisManHole();
    }

}

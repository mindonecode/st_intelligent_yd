package kr.co.mindone.intelligent.monitoring.service;

import kr.co.mindone.intelligent.monitoring.mapper.GisMapper;
import kr.co.mindone.intelligent.monitoring.vo.GisManholeVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class GisService {

    GisMapper gisMapper;

    public List<GisManholeVo> gisManhole() {
        return gisMapper.gisManHole();
    }

    public String inputGisInfo(MultipartFile xlsxFile) {


        //여기서 xlsx -> object 로 변환하자
//        requestBody.get('fileaa');








        return gisMapper.inputGisInfo();
    }

}

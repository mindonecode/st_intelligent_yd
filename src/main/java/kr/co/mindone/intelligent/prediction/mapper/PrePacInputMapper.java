package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import kr.co.mindone.intelligent.prediction.vo.PrePacInputVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface PrePacInputMapper {
    List<PrePacInputVO> getPacInput(Date time);
    int setPacInput(PrePacInputVO prePacInputVO);
}

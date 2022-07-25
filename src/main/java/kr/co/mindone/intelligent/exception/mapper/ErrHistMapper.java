package kr.co.mindone.intelligent.exception.mapper;

import kr.co.mindone.intelligent.exception.vo.ErrorHIst;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ErrHistMapper {
	int saveErrHist(ErrorHIst errorHIst);
}

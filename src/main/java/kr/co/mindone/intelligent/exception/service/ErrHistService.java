package kr.co.mindone.intelligent.exception.service;

import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.exception.mapper.ErrHistMapper;
import kr.co.mindone.intelligent.exception.vo.ErrorHIst;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class ErrHistService {
	ErrHistMapper errHistMapper;
	JWTSecret jwtSecret;

	public int saveErrHist(String token, ErrorHIst errorHIst){
		errorHIst.user_id = jwtSecret.getUserInfoFromToken(token).user_id;
		return errHistMapper.saveErrHist(errorHIst);
	}
	public int saveErrHist(ErrorHIst errorHIst){
		return errHistMapper.saveErrHist(errorHIst);
	}
}

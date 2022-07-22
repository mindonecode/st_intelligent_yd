package kr.co.mindone.intelligent.user.mapper;

import kr.co.mindone.intelligent.user.vo.AuthInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AuthMapper {
	/**
	 * 권한 정보 리스트를 가져오는 함수.
	 * @return
	 * 권한 정보 리스트
	 */
	List<AuthInfo> getAuthList();
}

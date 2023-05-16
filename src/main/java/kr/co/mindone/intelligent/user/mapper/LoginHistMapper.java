package kr.co.mindone.intelligent.user.mapper;

import kr.co.mindone.intelligent.user.vo.LoginHist;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LoginHistMapper {

    List<LoginHist> getLoginHistList();

	int getLoginHist(String userId);
}

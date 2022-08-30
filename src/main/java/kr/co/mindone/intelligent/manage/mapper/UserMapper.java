package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.user.vo.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface UserMapper {

    List<UserInfo> getUserInfo(String user_id);
}

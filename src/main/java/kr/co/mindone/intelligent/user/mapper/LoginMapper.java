package kr.co.mindone.intelligent.user.mapper;

import kr.co.mindone.intelligent.user.vo.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LoginMapper {
    List<UserInfo> getUsers();

    UserInfo getUser(String id);
    int saveUserInfo(UserInfo userInfo);

    int login(UserInfo loginUser);

    int tryLogin(UserInfo loginUser);
}

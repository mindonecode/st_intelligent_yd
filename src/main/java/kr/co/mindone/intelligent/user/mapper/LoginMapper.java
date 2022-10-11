package kr.co.mindone.intelligent.user.mapper;

import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import kr.co.mindone.intelligent.user.vo.LoginHist;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LoginMapper {
    List<UserInfo> getUsers();

    UserInfo getUser(String id);
    int saveUserInfo(UserInfo userInfo);
    int deleteUserInfo(UserInfo userInfo);
    int login(UserInfo loginUser);
    int loginHist(LoginHist loginHist);
    int logoutHist(LoginHist loginHist);

    int tryLogin(UserInfo loginUser);
}

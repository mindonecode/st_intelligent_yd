package kr.co.mindone.intelligent.user.service;

import com.google.gson.Gson;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.user.mapper.AuthMapper;
import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.PermissionDeniedDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class AuthService {
	private static final String MENU_CODE = "FN-CU-004";
	AuthMapper authMapper;
	JWTSecret jwtSecret;
	public int saveAuthInfoMenu(AuthMenuInfo authMenuInfo){
		if(!authMenuInfo.auth_cd.equals("AU00000001")){
			AuthMenuInfo authMenuInfoChecker = authMapper.getAuthMenu(authMenuInfo.auth_cd, authMenuInfo.menu_cd);
			if(!authMenuInfoChecker.insert_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
				throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
			}
		}
		return authMapper.saveFullAuthInfoMenu(authMenuInfo);
	}

	/**
	 * auth코드가 정상인지 여부를 판단한 후 메뉴 정보를 전체적으로 보내줌.
	 * @param token
	 * 유저의 토큰 정보(auth 코드를 가지고 있음)
	 * @param auth_cd
	 * 검색할 권한 코드(관리자의 경우 유저별 권한 코드에 대한 검색 조건을 정의할 수 있음)
	 * @return
	 * 검색된 정보의 menu 리스트 정보.
	 */
	public List<AuthMenuInfo> getAuthMenuList(String token, String auth_cd){
		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);
		log.debug("getAuthMenuList : "+new Gson().toJson(authMenuInfo));
		if(authMenuInfo.select_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
			return authMapper.getAuthMenuList(auth_cd);
		} else{
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}

	/**
	 * 권한 정보 리스트를 가져오는 함수.
	 * @return
	 * 권한 정보 리스트
	 */
    public List<AuthInfo> getAuthList() {
		List<AuthInfo> list = authMapper.getAuthList();
		return list;
    }
}

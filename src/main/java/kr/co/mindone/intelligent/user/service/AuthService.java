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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.PermissionDeniedDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class AuthService {
	private static final String MENU_CODE = "FN-CU-004";
	@Autowired
	AuthMapper authMapper;
	@Autowired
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
		if (token == null || auth_cd == null) {
			throw new IllegalArgumentException(ResponseMessage.NO_CONTENT);
		}
		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);

		if (authMenuInfo == null || authMenuInfo.select_yn == null) {
			throw new IllegalArgumentException(ResponseMessage.NO_CONTENT);
		}

		if (authMenuInfo.select_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())) {
			return authMapper.getAuthMenuList(auth_cd);
		} else {
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}

	public void saveAuthInfo(AuthInfo authInfo, String token) {
		if(authInfo == null || token == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}

		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		if(userInfo == null) {
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);

		if(authMenuInfo == null) {
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
//		log.debug("saveAuthInfo : "+new Gson().toJson(authMenuInfo));
		if(authMenuInfo.insert_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
			if(authInfo.getAuth_nm() == null || authInfo.getAuth_nm().trim().isEmpty()){
				throw new NullPointerException(ResponseMessage.NO_CONTENT);
			}else{
				authInfo.setRegt_id(userInfo.user_id);
				authMapper.saveAuthInfo(authInfo);
				AuthMenuInfo setAuthMenuInfo = new AuthMenuInfo();
				setAuthMenuInfo.auth_cd = authInfo.getAuth_cd();
				setAuthMenuInfo.setRegt_id(userInfo.user_id);
				if(setAuthMenuInfo == null){
					throw new NullPointerException(ResponseMessage.NO_CONTENT);
				}
				authMapper.settingAuthInfoMenu(setAuthMenuInfo);
			}
		} else{
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}

	public void updateAuthInfo(AuthInfo authInfo, String token) {
		if(authInfo == null || token == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		if(userInfo == null) {
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);
		if(authMenuInfo == null) {
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
//		log.debug("updateAuthInfo : "+new Gson().toJson(authMenuInfo));
		if(authMenuInfo.update_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
			if(authInfo.getAuth_nm() == null || authInfo.getAuth_nm().trim().isEmpty()){
				throw new NullPointerException(ResponseMessage.NO_CONTENT);
			}else {
				authInfo.setUpdt_id(userInfo.user_id);
				authMapper.updateAuthInfo(authInfo);
			}
		} else {
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}

	public void updateAuthMenu(AuthMenuInfo authMenuInfo, String token) {
		if(authMenuInfo == null || token == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		if(userInfo == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		AuthMenuInfo authMenuInfo2 = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);
		if(authMenuInfo2 == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}

//		log.debug("updateAuthMenu : "+new Gson().toJson(authMenuInfo2));
		if(authMenuInfo2.update_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
			authMenuInfo.setUpdt_id(userInfo.user_id);
			authMapper.updateAuthMenu(authMenuInfo);
		} else {
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}


	public List<Map<String, String>> getFullAuthMenuList(String token, String auth_cd) {
		if(token == null || auth_cd == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
		if(userInfo == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
		AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(userInfo.auth_cd, MENU_CODE);
		if(authMenuInfo == null){
			throw new NullPointerException(ResponseMessage.NO_CONTENT);
		}
//		log.debug("getFullAuthMenuList : "+new Gson().toJson(authMenuInfo));
		if(authMenuInfo.select_yn.equals(AuthMenuInfo.PERMISSION.GRANT.toString())){
			return authMapper.getFullAuthMenuList(auth_cd);
		} else{
			throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
		}
	}

	public List<AuthInfo> authNameCheck(String auth_cd) {
		return authMapper.authNameCheck(auth_cd);
	}
}

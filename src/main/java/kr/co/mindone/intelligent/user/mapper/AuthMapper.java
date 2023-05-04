package kr.co.mindone.intelligent.user.mapper;

import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AuthMapper {
	/**
	 * 권한 정보 리스트를 가져오는 함수.
	 * @return
	 * 권한 정보 리스트
	 */
	List<AuthInfo> getAuthList();

	/**
	 * auth코드에 따른 메뉴 리스트 가져오는 함수
	 * @param auth_cd
	 * auth code
	 * @return
	 * auth code에 따른 권한 값에 맞는 메뉴 리스트.
	 */
	List<AuthMenuInfo> getAuthMenuList(String auth_cd);
	/**
	 * auth코드에 따른 메뉴 하나만 가져오는 함수
	 * @param auth_cd
	 * auth code
	 * @param menu_cd
	 * menu code
	 * @return
	 * auth code에 따른 권한 값에 맞는 메뉴값.
	 */
	AuthMenuInfo getAuthMenu(String auth_cd, String menu_cd);

	/**
	 * menu 를 입력하는 함수
	 * @param authMenuInfo
	 * authMenuInfo.menu_cd가 null인 경우 모든 메뉴에 해당하는 정보를 등록.
	 * @return
	 * 등록된 갯수 반환.
	 */
	int saveFullAuthInfoMenu(AuthMenuInfo authMenuInfo);

	void saveAuthInfo(AuthInfo authInfo);

	void updateAuthInfo(AuthInfo authInfo);

	void updateAuthMenu(AuthMenuInfo authInfo);

	List<Map<String, String>> getFullAuthMenuList(String auth_cd);

	void settingAuthInfoMenu(AuthMenuInfo setAuthMenuInfo);

	List<AuthInfo> authNameCheck(String authCd);
}

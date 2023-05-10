package kr.co.mindone.intelligent.user.controller;

import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.optimization.vo.OptiCntrCndtVo;
import kr.co.mindone.intelligent.user.service.AuthService;
import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api(tags = "Authorization")
@AllArgsConstructor
@Slf4j
@RestController
@RequestMapping("auth")
public class AuthController extends BaseContoller {
	AuthService authService;


	@ApiOperation(
			value = "유저 권한 따른 메뉴 상태 저장",
			notes = "유저 권한에 따른 메뉴 상태 저장<br>CRUD 기준."
	)
	@PostMapping("save_auth_menu")
	public ResponseObject<HashMap<String, Integer>> saveAuthMenu(@RequestBody AuthMenuInfo authMenuInfo){
//		log.debug("saveAuthMenu");
		int saveCount = authService.saveAuthInfoMenu(authMenuInfo);
		HashMap<String, Integer> map = new HashMap<>();
		map.put("saveCount", saveCount);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, map);
	}

	@GetMapping("/get_auth_menu/{auth_cd}")
	public ResponseObject<List<AuthMenuInfo>> getAuthMenu(@RequestHeader HttpHeaders req, @PathVariable String auth_cd){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, authService.getAuthMenuList(token,auth_cd));
		}else{
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}

	@ApiOperation(
			value = "유저 권한 추가",
			notes = "유저 권한 코드는 따로 입력 필요X(자동 증가 추가)"
	)
	@PostMapping("save_auth")
	public ResponseObject<String> saveAuth(@RequestHeader HttpHeaders req, @RequestBody AuthInfo authInfo){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			authService.saveAuthInfo(authInfo,token);
			return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "insert complete");
		}else{
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}
	@ApiOperation(
			value = "권한 정보 업데이트",
			notes = "권한 사용유무 수정"
	)
	@PostMapping("update_auth")
	public ResponseObject<String> updateAuth(@RequestHeader HttpHeaders req, @RequestBody AuthInfo authInfo){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			authService.updateAuthInfo(authInfo, token);
			return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "update complete");
		}else {
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}

	@ApiOperation(
			value = "유저 권한에 따른 권한 별 메뉴 권한 수정 api",
			notes = "권한 별 메뉴 권한 수정만 가능한 api"
	)
	@PostMapping("update_auth_menu")
	public ResponseObject<String> updateAuthMenu(@RequestHeader HttpHeaders req, @RequestBody AuthMenuInfo authMenuInfo){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			authService.updateAuthMenu(authMenuInfo, token);
			return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "update complete");
		}else {
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}

	@GetMapping("/get_full_auth_menu/{auth_cd}")
	public ResponseObject<List<Map<String, String>>> getFullAuthMenu(@RequestHeader HttpHeaders req, @PathVariable String auth_cd){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			List<Map<String, String>> list = authService.getFullAuthMenuList(token,auth_cd);
			return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
		}else{
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}
	@ApiOperation(
			value = "로그인 유저 권한 받아서 권한명 반환",
			notes = "로그인 유저 권한 받아서 권한명 반환"
	)
	@GetMapping("authNameCheck/{auth_cd}")
	public ResponseObject<List<AuthInfo>> authNameCheck(@PathVariable String auth_cd){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, authService.authNameCheck(auth_cd));
	}
}

package kr.co.mindone.intelligent.user.controller;

import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.user.service.AuthService;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Api(tags = "Authorization")
@AllArgsConstructor
@Slf4j
@RestController
@RequestMapping("auth")
public class AuthController {
	AuthService authService;


	@ApiOperation(
			value = "유저 권한 따른 메뉴 상태 저장",
			notes = "유저 권한에 따른 메뉴 상태 저장<br>CRUD 기준."
	)
	@PostMapping("save_auth_menu")
	public ResponseObject saveAuthMenu(@RequestBody AuthMenuInfo authMenuInfo){
		log.debug("saveAuthMenu");
		int saveCount = authService.saveAuthInfoMenu(authMenuInfo);
		ResponseObject responseObject = new ResponseObject();
		responseObject.setCode(200);
		responseObject.setMessage(ResponseMessage.INSERT_SUCCESS);
		HashMap<String, Integer> map = new HashMap<>();
		map.put("saveCount", saveCount);
		responseObject.setData(map);
		return responseObject;
	}

	@GetMapping("/get_auth_menu/{auth_cd}")
	public ResponseObject getAuthMenu(@RequestHeader HttpHeaders req, @PathVariable String auth_cd){
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
		if(headers!=null&&headers.size()>0){
			String token = headers.get(0);
			ResponseObject responseObject = new ResponseObject();
			responseObject.setCode(200);
			responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
			responseObject.setData(authService.getAuthMenuList(token,auth_cd));
			return responseObject;
		}else{
			throw new JwtException(ResponseMessage.UNAUTHORIZED);
		}
	}
}

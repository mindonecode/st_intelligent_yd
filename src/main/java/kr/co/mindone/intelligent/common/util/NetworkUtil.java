package kr.co.mindone.intelligent.common.util;

import javax.servlet.http.HttpServletRequest;

public class NetworkUtil {
	/**
	 * IP 주소 가져오는 함수
	 * @param request
	 * IP 정보를 가지고 있는 request
	 * @return
	 * 가져온 IP 주소.
	 */
	public static String getIp(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null) {
			ip = request.getHeader("WL-Proxy-Client-IP"); // 웹로직
		}
		if (ip == null) {
			ip = request.getHeader("HTTP_CLIENT_IP");
		}
		if (ip == null) {
			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (ip == null) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}
}

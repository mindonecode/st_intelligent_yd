package kr.co.mindone.intelligent.user.vo;

import lombok.Getter;

import java.util.Date;

public class AuthMenuInfo {

	public enum PERMISSION {
		GRANT("y"), DENIED("n");
		private final String grant;
		PERMISSION(String grant) {
			this.grant = grant;
		}

		@Override
		public String toString() {
			return this.grant;
		}
	}
	public String auth_cd, menu_cd, select_yn, insert_yn, update_yn, delete_yn, regt_id, updt_id;
	public Date regt_dt, updt_dt;
}

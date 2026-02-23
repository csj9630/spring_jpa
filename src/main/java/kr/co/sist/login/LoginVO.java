package kr.co.sist.login;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString

//VO : 읽기 전용
public class LoginVO {
	private String id, name;
	private boolean flag;
	private Date input_date;
}

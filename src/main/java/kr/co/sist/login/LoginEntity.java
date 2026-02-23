package kr.co.sist.login;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="SPRING_MEMBER")


@Setter
@Getter
@ToString

public class LoginEntity {
	@Id
	@Column(name="ID",length=20)
	private String id;
	@Column(name="PASSWORD",length=200)
	private String password;
	@Column(name="NAME",length=20)
	private String name;
	@Column(name="INPUT_DATE",length=20)
	private Date input_date;
}

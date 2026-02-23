package kr.co.sist.day0202;

import java.math.BigDecimal;
import java.sql.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="EMP")

@Getter // Getter
@Setter // Setter
@ToString // ToString
public class EmpEntity {
	@Id
	@Column(name="empno")
	private Integer empno;

	@Column(name="ename", length = 10)
	private String ename;

	@Column(name="JOB", length = 9)
	private String job;

	@Column(name="MGR")
	private Integer mgr;

	@Column(name="HIREDATE")
	private Date hiredate;

	@Column(name="SAL", precision = 7, scale = 2)
	private BigDecimal sal;

	@Column(name="COMM", precision = 7, scale = 2)
	private BigDecimal comm;

	@Column(name="DEPTNO")
	private Integer deptno;

	
}

package kr.co.sist.day0202;

import org.springframework.data.jpa.repository.JpaRepository;

//JpaRepository를 보기 좋은 이름으로 쓰기 위해서만 만들어진 인터페이스.
public interface EmpRepository extends JpaRepository<EmpEntity, Integer> {
	
}

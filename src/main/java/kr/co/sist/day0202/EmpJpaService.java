package kr.co.sist.day0202;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class EmpJpaService {
	@Autowired
	public EmpRepository er;
	
	public List<EmpEntity> searchAllEmp(String column, String orderColumn){
		List<EmpEntity> list=null;

		System.out.println(er.count()+"개 레코드 검색");
//		Sort.
//		list=er.findAll();
		int orderNum = "asc".equals(orderColumn)? 0:1;
		Sort.Direction[] orderby = {Sort.Direction.ASC,Sort.Direction.DESC};
		list=er.findAll(Sort.by(orderby[orderNum],orderColumn));// sort 클래스를 사용하면 정렬 수행.

		return list;
	}//searchAllEmp
	
	@Transactional
	public EmpEntity searchOneEmp(int empno){
		EmpEntity ee=null;
		
		Optional<EmpEntity> opt = er.findById(empno);
		System.out.println( opt.isPresent() );//레코드가 존재하는 지?

		//예외를 변경하여 처리 : 예외 발생시 예외메시지를 서비스에서 생성하여 전달 할 수 있다.|
		opt.orElseThrow(()->new NoSuchElementException(empno+"번 사원없음"));

		ee=opt.get();//검색이 되면 객체가 나오지만, 검색이 되지 않으면 예외가 발생
		
		//ee 검색된 객체는 테이블고 ㅏ바인딩되어 있다
		//바인딩된 상태로 사용하려면
		//method 위에 @Transactional을 부여한다.
		
		ee.setEname("민병조");//--> DB 레코드값도 민병조로 바뀜.
		
		System.out.println(ee+"======================");
		return ee;
	}//searchOneEmp
	
	/**
	 * DB Table에 PK에 해당하는 값이 없다면 insert, 있다면 update 수행
	 * @param ee
	 */
	public EmpEntity saveEmp(EmpEntity ee) {
//		System.out.println(er.existsById(ee.getEmpno())+"======================");
		EmpEntity eeResult = er.save(ee);
		
		return eeResult;
	}//
	
	public boolean removeEmp(int empno) {
		boolean flag =false;
		Optional<EmpEntity> opt = er.findById(empno);
		
		if(flag = opt.isPresent()) {
			er.deleteById(empno);
		}//end if
		
		return flag;
	}//
}

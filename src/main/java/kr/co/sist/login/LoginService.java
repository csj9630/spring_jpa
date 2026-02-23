package kr.co.sist.login;

import java.sql.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
	@Value("${user.crypto.key}")
	private String key;
	@Value("${user.crypto.salt}")
	private String salt;
	
	@Autowired
	private LoginRepository lr;
	
	public LoginVO login(LoginEntity le) {
		LoginVO lvo = null;
		String name ="";
		String password="";
		boolean flag =false;
		Date inputDate = null;
		
		Optional<LoginEntity> opt= lr.findById(le.getId());
		if(opt.isPresent()) {//아이디에 해당하는 비번이 있나?
			password = opt.get().getPassword();//DB에서 가져온 비번.
			name =opt.get().getName();//DB에서 가져온 이름
			inputDate = opt.get().getInput_date();//DB에서 가져온 가입일
			//비번 비교
			PasswordEncoder pe = new BCryptPasswordEncoder();
			
			//입력한 pw와 db의 pw가 같은지 확인
			flag = pe.matches(le.getPassword(), password);
			
		}//end if
		
		if(flag) {
			TextEncryptor te = Encryptors.text(key, salt);
			name = te.decrypt(name);
			lvo = new LoginVO(le.getId(), name, flag, inputDate);
		}
		
		System.out.println("======로그인="+lvo+"==================");
		
		return lvo;
	}//method
}//class

package kr.co.sist.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	@Autowired
	private LoginService ls;
	
	@PostMapping("/loginProcess")
	public String loginProcess(LoginEntity le, HttpSession session, Model model) {
		LoginVO lvo = ls.login(le);
		if(lvo ==null) {
			model.addAttribute("loginResult", false);
			
		}else {
			session.setAttribute("sessionName", lvo.getName());
			session.setAttribute("sessionInputDate", lvo.getInput_date());
			session.setAttribute("sessionId", lvo.getId());
			
			//VO 통째로 세션 할당 가능.
			session.setAttribute("loginData", lvo);
			
			
			model.addAttribute("loginResult", true);
		}//else
		return "redirect:/";
	}//method
}//class

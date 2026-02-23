package kr.co.sist.day0202;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EmpJpaController {
	@Autowired
	private EmpJpaService ejs;

	@GetMapping("/")
	public String main() {
		return "index";
	}// method

	@PostMapping("/searchAllEmp")
	public String searchAllEmp(String column, String order, Model model) {
		model.addAttribute("empList", ejs.searchAllEmp(column, order));
		return "/emp/empList";
	}// method

	@PostMapping("/searchOneEmp")
	public String searchOneEmp(int empno, Model model){
		EmpEntity ee = ejs.searchOneEmp(empno);
		model.addAttribute("empData", ee);
		return "/emp/searchOneEmp";
	}// method
	
	@PostMapping("/removeEmp")
	public String removeEmp(int empno, Model model){
		boolean flag =ejs.removeEmp(empno);
		EmpEntity ee = ejs.searchOneEmp(empno);
		model.addAttribute("result", flag);
		return "/emp/removeResult";
	}// method
	
	@PostMapping("/addEmp")
	public String addEmp(EmpEntity ee , Model model){
		ejs.saveEmp(ee);
		model.addAttribute("empData", ee);

		return "/emp/searchOneEmp";
	}// method
	
	@ExceptionHandler(NoSuchElementException.class)
	public ModelAndView nsee(NoSuchElementException nsee) {
		ModelAndView mav = new ModelAndView();
		mav.setViewName("/err/empSearchErr");
		return mav;
	}
	/*
	 * @ExceptionHandler(NoSuchElementException.class) public ModelAndView
	 * nsee(NoSuchElementException nsee) { ModelAndView mav = new ModelAndView();
	 * mav.setViewName("/err/empAddErr"); return mav; }
	 */
	
}//class

package springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import springmvc.model.User;
import springmvc.services.UserService;

@Controller
public class ContactController {
	@Autowired
	private UserService userService;

	@ModelAttribute
	public void common(Model model) {
		model.addAttribute("head", "This is our Webpage");
		model.addAttribute("desc", "Welcome to all");

	}

	@RequestMapping("/contact")
	public String contact() {
		System.out.println("This is contact page");
		return "contact";
	}
// Read View data using httpServletRequest

//	@PostMapping("/processform")
//	public String handleForm(HttpServletRequest request) {
//		String username = request.getParameter("username");
//		String email = request.getParameter("email");
//		String password = request.getParameter("password");
//		String gender = request.getParameter("gender");
//		System.out.println(username + "\n" + email + "\n" + password + "\n" + gender);
//		return "";
//	}

// Read View data using @RequestParam annotations

//	@PostMapping("/processform")
//	public String handleForm(@RequestParam("username") String username, @RequestParam("email") String email,
//			@RequestParam("password") String password, @RequestParam("gender") String gender, Model model) {
//		System.out.println(username + "\n" + email + "\n" + password + "\n" + gender);
//		model.addAttribute("name", username);
//		model.addAttribute("email", email);
//		model.addAttribute("password", password);
//		model.addAttribute("gender", gender);
//		return "success";
//	}

//Read view data using @ModelAttribute Annotations
	@PostMapping("/processform")
	public String handleForm(@ModelAttribute User user, Model model) {

		System.out.println(user);
		if (user.getUsername().isBlank()) {
			return "redirect:/contact";
		}
		this.userService.createUser(user);

		return "success";

	}

}

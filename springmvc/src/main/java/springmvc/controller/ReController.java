package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class ReController {
	// Redirect using Redirect Prefix
//	@RequestMapping("/one")
//	public String one() {
//		System.out.println("This is one url");
//		return "redirect:/two";
//	}

	// Redirect using RedirectView
	@RequestMapping("/one")
	public RedirectView one() {
		System.out.println("This is one url");
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl("https://www.google.com/");
		return redirectView;
	}

	@RequestMapping("/two")
	public String two() {
		System.out.println("This is second url");
		return "contact";
	}
}

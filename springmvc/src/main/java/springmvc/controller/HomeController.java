package springmvc.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
	@RequestMapping("/home")
	public String home(Model model) {
		System.out.println("This is home url");
		model.addAttribute("name", "Jatin Thakur");
		List<String> friend = new ArrayList<String>();
		friend.add("Jatin");
		friend.add("Raj");
		friend.add("Piyush");
		model.addAttribute("f", friend);
		return "index";

	}

	@RequestMapping("/about")
	public String about() {
		System.out.println("This is about url");
		return "about";
	}

	@RequestMapping("/help")
	public ModelAndView help() {
		System.out.println("This is help url");
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("name", "jatin");
		modelAndView.setViewName("help");
		LocalDateTime dateTime = LocalDateTime.now();
		modelAndView.addObject("date", dateTime);
		List<String> friend = new ArrayList<String>();
		friend.add("Jatin");
		friend.add("Raj");
		friend.add("Piyush");
		modelAndView.addObject("f", friend);

		return modelAndView;

	}
}

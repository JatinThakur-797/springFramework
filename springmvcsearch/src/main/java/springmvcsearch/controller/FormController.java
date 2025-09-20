package springmvcsearch.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import springmvcsearch.dao.UserDao;
import springmvcsearch.model.User;

@Controller
public class FormController {
	UserDao userDao;

	@Autowired
	public FormController(UserDao userDao) {
		this.userDao = userDao;
	}

	@RequestMapping("/form")
	public String showForm(@ModelAttribute("user") User user) {
		return "complex-form";
	}

	@PostMapping("/handle")
	public String handle(@ModelAttribute("user") User user, RedirectAttributes redirectAttribute, HttpSession session,
			Model model) {

		System.out.println(user); // Now you can check user data

		// --- THIS IS THE NEW FILE HANDLING LOGIC ---
		MultipartFile file = user.getFile();

		if (!file.isEmpty()) {
			try {
				String fileName = file.getOriginalFilename();

				String error;
				if (!file.getContentType().equals("image/png")) {
					error = "file type must be .png not " + file.getContentType();
					redirectAttribute.addFlashAttribute("error", true);
					redirectAttribute.addFlashAttribute("pageError", error);
					return "redirect:/form";
				}
				if (file.getSize() > 102400) {
					error = "file size must be less than 100kb your file size " + (file.getSize() / 1024) + "kb";
					redirectAttribute.addFlashAttribute("error", true);
					redirectAttribute.addFlashAttribute("pageError", error);
					return "redirect:/form";
				}

				System.out.println(file.getContentType());
				System.out.println(file.getSize());
				System.out.println(file.getName());
				String savePath = session.getServletContext().getRealPath("/WEB-INF/resources/images/");

				File dest = new File(savePath + File.separator + fileName);

				dest.getParentFile().mkdirs();

				file.transferTo(dest);
				user.setProfileImageName(fileName);
				System.out.println("File saved successfully at: " + dest.getAbsolutePath());
				model.addAttribute("uploadedImageName", fileName);

			} catch (Exception e) {
				System.out.println("Error saving file: " + e.getMessage());
				return "form";
			}
		} else {
			System.out.println("No file was uploaded.");
		}

		userDao.saveUsers(user);

		return "success";
	}

	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(value = Exception.class)
	public String exceptionHandler() {
		return "error";
	}

}

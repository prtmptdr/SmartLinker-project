package com.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.helper.Message;
import com.scm.helper.MessageType;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {

	@Autowired
	private UserService userService;
	
	
	@GetMapping
	public String index() {
		return "redirect:/home";
	}
	
	
//	     #home
	@RequestMapping("/home")
	public String home(Model model) {
		System.out.println("Home page handler");
		
		
//		sending data to view
		model.addAttribute("name", "substring");
		model.addAttribute("youtubeChannel", "codeWithPritam");
		model.addAttribute("github" , "https://github.com/prtmptdr");
		return "home";
	}
	
	
	
//           #ABOUT
	@RequestMapping("/about")
	public String aboutPage(Model model) {
		model.addAttribute("isLogin", false);
		System.out.println("About page loading");
		return "about";
	}
	
//	          #SERVICES
	@RequestMapping("/services")
	public String servicesPage(){
		System.out.println("Services Page loading");
		return "services";
	}
	
	
	
//	                #CONTACT
	@RequestMapping("/contact")
	public String contactPage() {
		return "contact";
	}
	
//    #LOGIN
	
//	this is showing login page
@RequestMapping("/login")
public String login() {
return "login";
}



//#REGISTER
//  registration page
@RequestMapping("/register")
public String register(Model model) {
	UserForm userForm=new UserForm();
//	default data bhi daal skte he
	model.addAttribute("userForm", userForm);
return "register";
}

	

//	processing register

@RequestMapping(value="/do-register", method=RequestMethod.POST )
public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session) {
	System.out.println("processing registration");
//	 fetch the form data
//	 UserForm
	 System.out.println(userForm);
//	 validate
 if(rBindingResult.hasErrors()) {
	 return "register";
 }
	
//	 save to database
	
	
//	 userservice
	
//	 Userform--> user
	//User user= User.builder().name(userForm.getName()).email(userForm.getEmail()).password(userForm.getPassword()).about(userForm.getAbout()).phoneNumber(userForm.getPhoneNumber()).profilePic("https://www.google.com/search?q=default+profile+image&rlz=1C1ONGR_enIN1047IN1047&oq=default+pro&gs_lcrp=EgZjaHJvbWUqBwgAEAAYgAQyBwgAEAAYgAQyBwgBEAAYgAQyBggCEEUYOTIHCAMQABiABDIHCAQQABiABDIHCAUQABiABDIHCAYQABiABDIHCAcQABiABDIHCAgQABiABDIHCAkQABiABNIBCDYzNTdqMGo3qAIIsAIB8QUQxFEpztR8rfEFEMRRKc7UfK0&sourceid=chrome&ie=UTF-8#vhid=L5yGXpYbrReTzM&vssid=_KP7taIuBJpCZ4-EPgfDNuA0_44").build();
	    
	 User user= new User();
	 user.setName(userForm.getName());
	 user.setEmail(userForm.getEmail());
	 user.setPassword(userForm.getPassword());
	 user.setAbout(userForm.getAbout());
	 user.setPhoneNumber(userForm.getPhoneNumber());
	 user.setEnabled(false);
	 user.setProfilePic("https://i.pinimg.com/736x/82/85/96/828596ef925a10e8c1a76d3a3be1d3e5.jpg");
	
	 
	 User savedUser=userService.saveUser(user);
	    
	    System.out.println("user saved");
	
//	  userSErvice
//	  message = "Registration successful"
	    
//	    add the message
	   Message message = Message.builder().content("Registration Successfull").type(MessageType.green).build();
	    
	    session.setAttribute("message", message) ;
	    
	    
//	redirect to login page
	return "redirect:/register";
}
}

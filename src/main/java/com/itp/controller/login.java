package com.itp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;



@Controller
public class login {
	
//	Request method 'GET' not supported
	@GetMapping("/login")
	public String showLoginPage() {
	    return "login";   
	}
	
	@PostMapping("/login")
	public ModelAndView login(@RequestParam String username,  @RequestParam String password) 
	{
	    ModelAndView mv = new ModelAndView();
	    if (username.equals("admin") && password.equals("admin1234")) {
	        mv.setViewName("admin-dashboard");      // dynamic view
	        mv.addObject("message", "Welcome Admin!");
	    } 
	    else if (username.equals("user") && password.equals("user1234")) {
	        mv.setViewName("use-dashboard");      // dynamic view
	        mv.addObject("message", "Welcome User!");
	    }
	else {
	        mv.setViewName("error");          // another dynamic view
	        mv.addObject("message", "Invalid Credentials!");
	    }
	    return mv;
	}


}

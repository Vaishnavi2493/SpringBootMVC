package com.aadiandjava.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TestController 
{
	
	 @GetMapping("/teacher")
		public String home(Model model)
		{
			String msg="Teacher Controller";
			
			model.addAttribute("message",msg);
			
			User u1=new User("Vaishnavi","vaishu2493");
			
			model.addAttribute("user",u1);
			
			return "home";
		}
	 
	 @GetMapping("/papa")
	  public String about(Model model)
	  {
		  
		  
		  String msg="Good Morning Pappa....Have A Nice Dayy";
		  
		 model.addAttribute("message",msg);
		  
		  model.addAttribute("subject",Arrays.asList("java","Advanced Java","Spring Boot"));
		  
		  model.addAttribute("skills", Arrays.toString(new String [] {"Communication","Team Work","Confidence"}));
		  
		  return "about";
	  }

	 
	 @GetMapping("/mumma")
	  public String service(Model model)
	  {
		
		model.addAttribute("message","Good Morning Mumma Have a Nice day");
		
		Student s1=new Student(1,"Vaishnavi","SEIT",8.95);
		model.addAttribute("student",s1);
		
		return "service";
	  }
	 
	 @GetMapping("/butterscotch")
	  public String contact(Model model)
	  {
		  model.addAttribute("message","Good Morning My ButterScotch");
		  
		  model.addAttribute("employee",Arrays.toString(new String[] {"Omkar","Sahil","Lalaji"}));
		  
		  model.addAttribute("product",List.of("Laptop","IPhone","Clothes"));
		  
		  return "contact";
	  }
}

package com.aadiandjava.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController 
{
  @GetMapping("/home")
	public ModelAndView home()
	{
		ModelAndView mav=new ModelAndView();
		
		mav.setViewName("home");
		
		String msg="MVC Stands For Model View Controller";
		
		mav.addObject("message",msg);
		
		User u1=new User("Vaishnavi","vaishu2493");
		
		mav.addObject("user",u1);
		
		return mav;
	}
  
  @GetMapping("/about")
  public ModelAndView about()
  {
	  ModelAndView mav=new ModelAndView();
	  
	  mav.setViewName("about");
	  
	  String msg="Good Morning Guyss....Have A Nice Dayy";
	  
	  mav.addObject("message",msg);
	  
	  mav.addObject("subject",Arrays.asList("java","Advanced Java","Spring Boot"));
	  
	  mav.addObject("skills", Arrays.toString(new String [] {"Communication","Team Work","Confidence"}));
	  
	  return mav;
  }
  
  @GetMapping("/service")
  public ModelAndView service()
  {
	ModelAndView mav=new ModelAndView();
	
	mav.addObject("message","Student Data");
	
	Student s1=new Student(1,"Vaishnavi","SEIT",8.95);
	mav.addObject("student",s1);
	
	return mav;
  }
  
  @GetMapping("/contact")
  public ModelAndView contact()
  {
	  ModelAndView mav=new ModelAndView();
	  
	  mav.addObject("message","Good Morning Mere Pyare Bachoo");
	  
	  mav.addObject("employee",Arrays.toString(new String[] {"Omkar","Sahil","Lalaji"}));
	  
	  mav.addObject("product",List.of("Laptop","IPhone","Clothes"));
	  
	  return mav;
  }
	

}

package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CourseController {

	/*
	 * @RequestMapping("/") public ModelAndView course(@RequestParam("cname") String
	 * coursename) {
	 * 
	 * ModelAndView mv=new ModelAndView(); mv.addObject("cname",coursename);
	 * mv.setViewName("course"); return mv; }
	 */
	
	@GetMapping("/")
	public String cust() {
		return "form";
	}
	
	@PostMapping("/details")
	public String view(@RequestParam("id") String id,
			           @RequestParam("name") String name,
			           @RequestParam("age") String age,ModelMap m) {
		m.put("id", id);
		m.put("name", name);
		m.put("age", age);
		return "view";
	}
	
	
}

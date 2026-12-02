package com.naresh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class QueryController {
	//http://localhost:8484/SubbuTechTalkApp/getInfo?name=Vishal&course=JavaFullStack
	@GetMapping("/getInfo")
	public String getSomeInfo(@RequestParam("name")String n,@RequestParam("course")String c,Model model) {
		String info="Hello "+n+" I hope you are learning this "+c+" course";
		model.addAttribute("msg", info);
		return "home";
	}
}

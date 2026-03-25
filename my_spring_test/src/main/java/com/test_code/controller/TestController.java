package com.test_code.controller;

import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	 @GetMapping("/add")
	public String test() {
		return "tested ed";
	}
}

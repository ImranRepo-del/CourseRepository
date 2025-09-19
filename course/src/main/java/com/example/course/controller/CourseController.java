package com.example.course.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
      @GetMapping("/a")
	  public String greet() {
		   return "Welcome to course service";
	  }
}

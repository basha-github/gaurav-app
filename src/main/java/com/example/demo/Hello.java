package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
	
	@GetMapping("/gaurav/hello")
	public String sayHello(@RequestParam String name) {
		
		return name+" Hello ";
	}
	
	@GetMapping("/nos/find/max")
	public String findMaxMin(@RequestParam int a,int b,int c) {
		
		int max=0,min=0;
		
		if(a>b) {
			max=a;min=b;
		}
		else {
			max=b;min=a;
		}
		if(c>max) max=c;
		if(c<min) min=c;
		
		
		return "max-->"+max+"..min--->"+min;
	}

}



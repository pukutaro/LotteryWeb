package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Lottery {

	@RequestMapping("/lottery")
	public String start() {
		double fn = Math.random();
		if(fn >= 0.7) {
			return "greatLottery.html";
		} else if(fn >= 0.4) {
			return "middleLorrery.html";
		} else if(fn >=0.1){
			return "smallLottery.html";
		} else {
			return "misLottery.html";
		}
	}
}

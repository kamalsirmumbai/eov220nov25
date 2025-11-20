package com.kamalsir.EvenOdd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "*")
public class EvenOddApplication {

	public static void main(String[] args) {
		SpringApplication.run(EvenOddApplication.class, args);
	}

	@GetMapping("/check/{num}")
	public String check(@PathVariable int num)
	{
		String msg = "";
		if (num % 2 == 0)
			msg = "num = " + num + " is even ";
		else
			msg = "num = " + num + " is odd ";
		return msg;
	}

}

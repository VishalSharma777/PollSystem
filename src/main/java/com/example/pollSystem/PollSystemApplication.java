package com.example.pollSystem;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PollSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PollSystemApplication.class, args);
		
		
		Map<String,String> m =new HashMap<>();
		m.put("null", "one");
		m.put("null", "two");
		m.put("key", "three");

		System.out.println(m);
	}

}

package com.example.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

		@Autowired //filed injection
		Laptop lap;
			
		public void build() {
			lap.compile();
			System.out.println("Builder Function Called Sucessfully");
			
		}
}

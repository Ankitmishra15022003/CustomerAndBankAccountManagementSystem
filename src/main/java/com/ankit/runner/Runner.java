package com.ankit.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ankit.service.BankService;

@Component
public class Runner implements CommandLineRunner {

	@Autowired
	private BankService service;

	@Override
	public void run(String... args) throws Exception {
		service.createData();
		System.out.println("Data saved successfully");

	}

}

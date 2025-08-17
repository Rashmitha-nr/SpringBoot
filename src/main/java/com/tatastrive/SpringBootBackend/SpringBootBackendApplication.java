package com.tatastrive.SpringBootBackend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBackendApplication.class, args);
	}
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public void run(String... args) throws Exception {
		Employee employee=new Employee();
		employee.setId(1);
		employee.setName("Rashmitha");
		employee.setAddress("Bangalore");
		employee.setId(2);
		employee.setName("Mahima");
		employee.setAddress("bangalore");
		employeeRepository.save(employee);
	}
}

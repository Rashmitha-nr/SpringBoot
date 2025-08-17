package com.tatastrive.SpringBootBackend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/demo")
public class EmployeeControler {
    @Autowired
   private EmployeeRepository employeeRepository;
    @GetMapping
    public List<Employee> getAllEMpDetails(){
        return employeeRepository.findAll();
    }
@PostMapping
public Employee insertemp(@RequestBody Employee employee) {
    return employeeRepository.save(employee);
}
@GetMapping("{id}")
public Employee getempbyid(@PathVariable long id){
        return employeeRepository.findById(id).orElse(null);
}
@PutMapping("{id}")
public Employee updateemp(@PathVariable long id,@RequestBody Employee e){
        Employee employee1=employeeRepository.findById(id).orElse(null);
        employee1.setName(e.getName());
        employee1.setAddress(e.getAddress());
        return employeeRepository.save(employee1);

}
@DeleteMapping("{id}")
public Employee deleteemp(@PathVariable long id){
        Employee employee2=employeeRepository.findById(id).orElse(null);
        if(employee2!=null){
            employeeRepository.delete(employee2);
        }
        return employee2;
}
}


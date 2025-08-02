package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.controller;


import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntitiy;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {



    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }






//    @GetMapping(path = "/getSecretMessage")
//    public String getMySuperSecretMessage(){
//        return "message is: Rakesh@uier";
//    }
//    @GetMapping(path = "/{employeeId}")
//    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
//        return new EmployeeDTO(employeeId,"Rakesh","Rakesh@gmail.com",22, LocalDate.of(2025,7,31),true);
//    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeEntitiy getEmployeeById(@PathVariable(name = "employeeId") Long id){
        return employeeRepository.findById(id).orElse(null);
    }


//    @GetMapping
//    public String getAllEmployees(@RequestParam(required = false) Integer age
//            ,@RequestParam(required = false) String sortBy){
//        return "Hi age"+age+" "+sortBy;
//    }


    @GetMapping
    public List<EmployeeEntitiy> getAllEmployees(@RequestParam(required = false,name = "inputAge") Integer age
            , @RequestParam(required = false) String sortBy){
        return employeeRepository.findAll();
    }
//    @PostMapping
//    public String createNewEmployee(){
//        return "Hello From POST";
//    }

    @PutMapping String updateEmployeeById(){
        return "Hello from Put";
    }

//    @PostMapping
//    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
//        inputEmployee.setId(100L);
//        return inputEmployee;
//    }

    @PostMapping
    public EmployeeEntitiy createNewEmployee(@RequestBody EmployeeEntitiy inputEmployee){

        return employeeRepository.save(inputEmployee) ;
    }







}

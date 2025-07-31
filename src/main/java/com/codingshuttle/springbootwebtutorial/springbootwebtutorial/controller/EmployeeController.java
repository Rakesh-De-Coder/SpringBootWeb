package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.controller;


import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {




//    @GetMapping(path = "/getSecretMessage")
//    public String getMySuperSecretMessage(){
//        return "message is: Rakesh@uier";
//    }
    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
        return new EmployeeDTO(employeeId,"Rakesh","Rakesh@gmail.com",22, LocalDate.of(2025,7,31),true);
    }


    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) Integer age
            ,@RequestParam(required = false) String sortBy){
        return "Hi age"+age+" "+sortBy;
    }
//    @PostMapping
//    public String createNewEmployee(){
//        return "Hello From POST";
//    }

    @PutMapping String updateEmployeeById(){
        return "Hello from Put";
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
        inputEmployee.setId(100L);
        return inputEmployee;
    }







}

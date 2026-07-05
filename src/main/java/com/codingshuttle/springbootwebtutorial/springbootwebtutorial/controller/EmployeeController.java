package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.controller;


import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntitiy;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repository.EmployeeRepository;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {




    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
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
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id){
        return employeeService.getEmployeeById(id);
    }


//    @GetMapping
//    public String getAllEmployees(@RequestParam(required = false) Integer age
//            ,@RequestParam(required = false) String sortBy){
//        return "Hi age"+age+" "+sortBy;
//    }


    @GetMapping
    public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false,name = "inputAge") Integer age
            , @RequestParam(required = false) String sortBy){
        return employeeService.getAllEmployee();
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
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){

        return employeeService.createNewEmployee(inputEmployee) ;
    }







}

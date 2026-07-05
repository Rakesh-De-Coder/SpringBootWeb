package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.service;


import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntitiy;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private  final EmployeeRepository employeeRepository;
    private  final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id) {

        EmployeeEntitiy employeeEntitiy= employeeRepository.findById(id).orElse(null);
//        return new EmployeeDTO(employeeEntitiy.getId(),employeeEntitiy.getName(),employeeEntitiy.getEmail())
//        this problem occurs with each method and with each entity (employee) what if we have 100th of such entity so To
//        Tackle common problem model mapper is used

//        ModelMapper mapper=new ModelMapper();
        return modelMapper.map(employeeEntitiy,EmployeeDTO.class);

    }

    public List<EmployeeDTO> getAllEmployee() {

        List<EmployeeEntitiy>employeeEntitiys= employeeRepository.findAll();
        return employeeEntitiys
                .stream()
                .map(employeeEntitiy -> modelMapper.map(employeeEntitiy,EmployeeDTO.class))
                .collect(Collectors.toList());

    }

    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntitiy toSaveEntity=modelMapper.map(inputEmployee,EmployeeEntitiy.class);
        EmployeeEntitiy savedEmployeeEntity=  employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity,EmployeeDTO.class);
    }
}

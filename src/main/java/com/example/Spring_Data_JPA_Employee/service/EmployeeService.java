package com.example.Spring_Data_JPA_Employee.service;

import com.example.Spring_Data_JPA_Employee.dto.EmployeeDtoRequest;
import com.example.Spring_Data_JPA_Employee.dto.EmployeeDtoResponse;
import org.springframework.stereotype.Service;

@Service
public interface EmployeeService {
   EmployeeDtoResponse create(EmployeeDtoRequest request);

   EmployeeDtoResponse getAll();

   EmployeeDtoResponse getById(Long id);

   EmployeeDtoResponse findByFirstName(String firstName);

   EmployeeDtoResponse findByLastName(String lastName);

   EmployeeDtoResponse findFirstByOrderByIdDesc();

   EmployeeDtoResponse updateById(Long id,EmployeeDtoRequest request);

   EmployeeDtoResponse deleteById(Long id);
}

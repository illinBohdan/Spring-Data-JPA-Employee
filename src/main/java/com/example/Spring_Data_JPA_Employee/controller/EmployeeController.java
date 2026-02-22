package com.example.Spring_Data_JPA_Employee.controller;

import com.example.Spring_Data_JPA_Employee.dto.EmployeeDtoRequest;
import com.example.Spring_Data_JPA_Employee.dto.EmployeeDtoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.Spring_Data_JPA_Employee.service.*;

// @RestController - комбінація @Controller і @ResponseBody,
// що означає, що замість рендерингу сторінок він просто відповідає
// даними, які ми йому надали.
// Це природно для REST API, повертати інформацію після
// потрапляння в кінцеву точку API.
// @GetMapping, @DeleteMapping, @PostMapping
// зазначають типи HTTP-запитів, які оброблюють методи.
// Це похідні варіанти анотації @RequestMapping з методом
// RequestMethod.METHOD, встановленим для відповідних типів.
// @RequestMapping зіставляє REST-запити з контролером або
// методами оброблювача.
@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDtoResponse> createUser(
            @RequestBody EmployeeDtoRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<EmployeeDtoResponse> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> getUserById(
            @PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getById(id));
    }

    // Отримання даних за firstName.
    // Record(s) exist(s):
    // GET http://localhost:8080/api/v1/users/by-first-name?firstName=Alice
    // GET http://localhost:8080/api/v1/users/by-first-name?firstName=John
    // Record(s) does/do not exist:
    // GET http://localhost:8080/api/v1/users/by-first-name?firstName=Mary
    // GET http://localhost:8080/api/v1/users/by-first-name?firstName=Sam
    @GetMapping("/by-first-name")
    public ResponseEntity<EmployeeDtoResponse> getByFirstName(
            @RequestParam("firstName") final String firstName) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findByFirstName(firstName));
    }

    // Отримання даних за lastName.
    // Record(s) exist(s):
    // GET http://localhost:8080/api/v1/users/by-last-name?lastName=Man
    // GET http://localhost:8080/api/v1/users/by-last-name?lastName=Sunny
    // Record(s) does/do not exist:
    // GET http://localhost:8080/api/v1/users/by-last-name?lastName=Debian
    // GET http://localhost:8080/api/v1/users/by-last-name?lastName=Barton
    @GetMapping("/by-last-name")
    public ResponseEntity<EmployeeDtoResponse> getByLastName(
            @RequestParam("lastName") final String lastName) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findByLastName(lastName));
    }

    // Отримання останього запису.
    // GET http://localhost:8080/api/v1/users/last-record
    @GetMapping("/last-record")
    public ResponseEntity<EmployeeDtoResponse> getLastUserRecord() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.findFirstByOrderByIdDesc());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> updateUserById(
            @PathVariable("id") Long id,
            @RequestBody EmployeeDtoRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.updateById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> deleteUserById(
            @PathVariable(value = "id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.deleteById(id));
    }
}

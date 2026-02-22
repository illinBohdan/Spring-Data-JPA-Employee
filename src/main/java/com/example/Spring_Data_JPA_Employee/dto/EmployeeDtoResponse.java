package com.example.Spring_Data_JPA_Employee.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import com.example.Spring_Data_JPA_Employee.entity.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDtoResponse {
    int status;
    String reasonPhrase;
    String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Employee employee;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    List<Employee> employeeList;

    // Внутрішній enum з можливими текстами
    // відповіді (response) сервера
    @Getter
    public enum Message {

        SUCCESS_CREATE_MSG("Employee has been created successfully."),
        FAILURE_CREATE_MSG("Employee has not been created!"),
        SUCCESS_GET_LIST_MSG("Employee list has been fetched successfully."),
        FAILURE_GET_LIST_MSG("Employee list has not been found!"),
        SUCCESS_GET_BY_ID_MSG("Employee with id %s has been fetched successfully."),
        FAILURE_GET_BY_ID_MSG("Employee with id %s has not been found!"),
        SUCCESS_UPDATE_BY_ID_MSG("Employee with id %s has been updated successfully."),
        SUCCESS_DELETE_BY_ID_MSG("Employee with id %s has been deleted successfully."),
        SUCCESS_GET_LAST_RECORD_MSG("It's the last Employee record."),
        FAILURE_GET_LAST_RECORD_MSG("Can not find the last Employee record."),
        SUCCESS_GET_LIST_BY_FIRST_NAME_MSG("Employee list has been fetched by first name successfully."),
        SUCCESS_GET_LIST_BY_LAST_NAME_MSG("Employee list has been fetched by last name successfully.");


        private final String message;

        Message(String message) {
            this.message = message;
        }
    }
}

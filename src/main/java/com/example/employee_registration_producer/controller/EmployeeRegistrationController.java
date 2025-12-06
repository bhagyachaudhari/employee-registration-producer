package com.example.employee_registration_producer.controller;

import com.example.employee_registration_producer.domain.Employee;
import com.example.employee_registration_producer.producer.EmployeeRegistrationProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeRegistrationController {

    @Autowired
    private EmployeeRegistrationProducer producer;

    @PostMapping(value = "register")
    public void register(@RequestBody Employee employee) {
        producer.sendMessage(employee);
    }

}

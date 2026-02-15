package com.example.employeemanagement.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

   @Entity
   @Data
   @Table(name = "employees")
   public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotNull
        @NotBlank(message = "Name must not be blank")
        String name;

        @NotBlank(message = "Email must not be blank")
        @Email(message = "Email should be valid")
        private String email;

        @NotNull(message = "Salary must not be null")
        private Double salary;


    }




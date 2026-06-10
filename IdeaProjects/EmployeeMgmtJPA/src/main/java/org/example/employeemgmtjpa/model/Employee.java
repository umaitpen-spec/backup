package org.example.employeemgmtjpa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer student_id;

    private String student_name;

    private double salary;

    private Date created_At;

    private Date modified_At;
}

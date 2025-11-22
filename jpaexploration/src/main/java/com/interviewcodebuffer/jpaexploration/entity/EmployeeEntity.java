package com.interviewcodebuffer.jpaexploration.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="Employee_tbl")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    private String name;

    private String department;

    private  String location;
}

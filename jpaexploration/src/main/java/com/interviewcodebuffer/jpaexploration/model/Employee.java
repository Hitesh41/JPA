package com.interviewcodebuffer.jpaexploration.model;

import lombok.Data;

@Data
public class Employee {

    private int id;
    private String name;

    private String department;

    private  String location;
}

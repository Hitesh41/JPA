package com.interviewcodebuffer.jpaexploration.repository;

import com.interviewcodebuffer.jpaexploration.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Integer> {
}

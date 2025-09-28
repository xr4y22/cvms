package com.example.cvms.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
 
import com.example.cvms.entity.Salary;

public interface SalaryRepository  extends MongoRepository<Salary,String> {
   // Optional<Salary> findByVacancyId(String vacancyId);
    
} 
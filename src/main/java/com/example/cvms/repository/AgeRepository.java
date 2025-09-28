package com.example.cvms.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.cvms.entity.Age;
 
 
public interface AgeRepository  extends MongoRepository<Age,String> {
   //  Optional<Age> findByVacancyId(String vacancyId);
}

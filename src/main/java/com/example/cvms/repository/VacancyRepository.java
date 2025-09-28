package com.example.cvms.repository;
import com.example.cvms.entity.Vacancy;
import org.springframework.data.mongodb.repository.MongoRepository;
 import org.springframework.stereotype.Repository;

  @Repository
public interface VacancyRepository  extends MongoRepository<Vacancy,String> {

}  

package com.example.cvms.repository;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
 
import com.example.cvms.entity.Gender;

public interface GenderRepository  extends MongoRepository<Gender,String> {
    //Optional<Gender> findByVacancyId(String vacancyId);
}

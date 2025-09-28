package com.example.cvms.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.cvms.entity.Criteria;
 import org.springframework.stereotype.Repository;
 
 @Repository
public interface CriteriaRepository extends MongoRepository<Criteria,String>{
    
}

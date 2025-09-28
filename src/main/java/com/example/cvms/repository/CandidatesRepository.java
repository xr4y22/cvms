package com.example.cvms.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.cvms.entity.Candidates;
import java.util.Optional;

public interface CandidatesRepository extends MongoRepository<Candidates,String>{
     Optional<Candidates> findByEmail(String email);
}
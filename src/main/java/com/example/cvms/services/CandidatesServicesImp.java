package com.example.cvms.services;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.cvms.repository.CandidatesRepository;
import com.example.cvms.entity.Candidates;
import java.util.Optional;
 
@Service
public class CandidatesServicesImp implements CandidatesServices {
     @Autowired
    private CandidatesRepository CandidatesRepository;

    @Override
     public List<Candidates> getAll() {
        return CandidatesRepository.findAll();
        
    }

    @Override
    public void create(Candidates candidates) {
          Optional<Candidates> candidate = CandidatesRepository.findByEmail(candidates.getEmail());
          if(candidate.isPresent()){
            throw new IllegalArgumentException("Email already exists");
          }
          CandidatesRepository.save(candidates);
       // return books;
    }

    @Override
    public void update(String id, Candidates updatedCandidates) {
        Optional<Candidates> candidate = CandidatesRepository.findById(id);
        if (candidate.isPresent()) {
            Candidates existingCandidate = candidate.get();
            existingCandidate.setName(updatedCandidates.getName());
            existingCandidate.setEmail(updatedCandidates.getEmail());
            existingCandidate.setGender(updatedCandidates.getGender());
            existingCandidate.setBirthDate(updatedCandidates.getBirthDate());
            existingCandidate.setCurrentSalary(updatedCandidates.getCurrentSalary());
            CandidatesRepository.save(existingCandidate);
        }
    
    }

    @Override
    public void delete(String id) {
          CandidatesRepository.deleteById(id);
       // return books;
    }
}

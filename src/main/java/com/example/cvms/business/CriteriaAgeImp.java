package com.example.cvms.business;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cvms.entity.Age;
import com.example.cvms.entity.Candidates;
import com.example.cvms.entity.Vacancy;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.cvms.models.RankModel;
import com.example.cvms.repository.AgeRepository;
import com.example.cvms.repository.VacancyRepository;

import java.time.Period;

@Service
public class CriteriaAgeImp implements CriteriaType {
    
    // @Autowired
    // private VacancyRepository vacancyRepository;

    @Override 
    public List<RankModel> Get(List<Candidates> candidates, String vacancyId,VacancyRepository vacancyRepository){
        List<RankModel> candidatesList = new ArrayList<>() ; 
        Age age = vacancyRepository.findById(vacancyId).get().getAge();
       // Optional<Age> age = ageRepository.findByVacancyId(vacancyId);
        Integer minAge =0;
        Integer maxAge = 0;
        Integer weight = 0;
        if(age!=null){
              minAge = age.getMin();
              maxAge = age.getMax();
              weight = age.getWeight();
        }
        int batchSize = 10;
         for (int i = 0; i < candidates.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, candidates.size());
                List<Candidates> currentBatch = candidates.subList(i, endIndex);

                for(Candidates candidate : currentBatch){
                    RankModel rank = new RankModel();
                    rank.setName(candidate.getName());
                    rank.setEmail(candidate.getEmail());
                    rank.setRank(0);
                    rank.setScore(0);
                    LocalDate currentDate = LocalDate.now();
                    Period candidateAge = Period.between(candidate.getBirthDate(), currentDate);
                    if(candidateAge.getYears() >= minAge && candidateAge.getYears() <= maxAge){
                        rank.setScore(weight);
                
                    }
                    candidatesList.add(rank);
                }
         }
      
         return candidatesList;
    }
}

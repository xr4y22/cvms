package com.example.cvms.business;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cvms.entity.Age;
import com.example.cvms.entity.Candidates;
import com.example.cvms.entity.Gender;
import com.example.cvms.models.RankModel;
import com.example.cvms.repository.AgeRepository;
import com.example.cvms.repository.GenderRepository;
import com.example.cvms.repository.VacancyRepository;

@Service
public class CriteriaGenderImp implements CriteriaType {
    //  @Autowired
    // private VacancyRepository vacancyRepository;
    @Override 
    public List<RankModel> Get(List<Candidates> candidates, String vacancyId,VacancyRepository vacancyRepository){
        List<RankModel> candidatesList = new ArrayList<>() ; 
         Gender gender = vacancyRepository.findById(vacancyId).get().getGender();
      //  Optional<Gender> gender = genderRepository.findByVacancyId(vacancyId);
        String candidateGender="";
        Integer weight=0;
        if(gender!=null){
              candidateGender = gender.getGender();
              weight = gender.getWeight();
         }

        int batchSize = 10;
         for (int i = 0; i < candidates.size(); i += batchSize) {
              int endIndex = Math.min(i + batchSize, candidates.size());
              List<Candidates> currentBatch = candidates.subList(i, endIndex);

              for(Candidates candidate : currentBatch){
                RankModel rank = new RankModel();
                rank.setName(candidate.getName());
                rank.setEmail(candidate.getEmail());
                rank.setScore(0);
                rank.setRank(0);
                if(candidate.getGender().toLowerCase().equals(candidateGender.toLowerCase()) || candidateGender.toLowerCase().equals("ANY".toLowerCase())){
                  rank.setScore(weight);
                } 
                candidatesList.add(rank);
              }
         }
        
         return candidatesList;
    }
}

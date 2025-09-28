package com.example.cvms.business;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.cvms.entity.Candidates;
import com.example.cvms.entity.Gender;
import com.example.cvms.entity.Salary;
import com.example.cvms.models.RankModel;
import com.example.cvms.repository.SalaryRepository;
import com.example.cvms.repository.VacancyRepository;

@Service
public class CriteriaSalarayImp implements CriteriaType{
  //  @Autowired
  //   private VacancyRepository vacancyRepository;

    @Override 
    public List<RankModel> Get(List<Candidates> candidates, String vacancyId,VacancyRepository vacancyRepository){
        List<RankModel> candidatesList = new ArrayList<>() ; 
        int batchSize = 10;
         Salary salary = vacancyRepository.findById(vacancyId).get().getSalary();
       // Optional<Salary> salary = salaryRepository.findByVacancyId(vacancyId);
        Integer minAge =0;
        Integer maxAge = 0;
        Integer weight = 0;
        if(salary != null){
              minAge = salary.getMin().intValue();
              maxAge = salary.getMax().intValue();
              weight = salary.getWeight();
        }

         for (int i = 0; i < candidates.size(); i += batchSize) {
              int endIndex = Math.min(i + batchSize, candidates.size());
              List<Candidates> currentBatch = candidates.subList(i, endIndex);

              for(Candidates candidate : currentBatch){
                RankModel rank = new RankModel();
                rank.setName(candidate.getName());
                rank.setEmail(candidate.getEmail());
                rank.setScore(0);
                rank.setRank(0);
                if(candidate.getCurrentSalary().intValue() >= minAge && candidate.getCurrentSalary().intValue() <= maxAge){
                  rank.setScore(weight);
                }
                candidatesList.add(rank);
              }
         }  
         
         return candidatesList;
    }
}

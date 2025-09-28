package com.example.cvms.business;
 
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.example.cvms.entity.Criteria;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.entity.Candidates;
import com.example.cvms.services.VacancyServices;
import com.example.cvms.services.CandidatesServices;
import com.example.cvms.models.RankModel;
import com.example.cvms.repository.VacancyRepository;

import java.util.List;
public  class CriteriaBll {
     
    //  @Autowired
    // private CandidatesServices candidatesServices;

    private Integer weight;
    private List<Candidates> candidates;
    CriteriaType criteriaType;
    private String vacancyId;
    private VacancyRepository vacancyRepository;

    public CriteriaBll(String vacancyId, VacancyRepository vacancyRepository, CandidatesServices candidatesServices){
        this.vacancyId = vacancyId;
        this.vacancyRepository = vacancyRepository;
     

        this.candidates = candidatesServices.getAll();
    }

    public Integer getWeight(){
        return weight;
    }

    public List<Candidates> getCandidates(){
        return candidates;
    }

    public List<RankModel> getList(){
        return criteriaType.Get(candidates, this.vacancyId, vacancyRepository);
    }
    
}  
package com.example.cvms.business;

import com.example.cvms.repository.VacancyRepository;
import com.example.cvms.services.CandidatesServices;

public class CriteriaGender extends CriteriaBll{
     public CriteriaGender(String vancancyId, VacancyRepository vacancyRepository, CandidatesServices candidatesServices){
        super(vancancyId, vacancyRepository,candidatesServices);
        this.criteriaType = new CriteriaGenderImp();
    }
}

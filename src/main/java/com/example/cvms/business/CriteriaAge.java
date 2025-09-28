package com.example.cvms.business;

import com.example.cvms.repository.VacancyRepository;
import com.example.cvms.services.CandidatesServices;

public class CriteriaAge  extends CriteriaBll{
    public CriteriaAge(String vancancyId, VacancyRepository vacancyRepository, CandidatesServices candidatesServices){
        super(vancancyId, vacancyRepository,candidatesServices);
        this.criteriaType = new CriteriaAgeImp();
    }
}

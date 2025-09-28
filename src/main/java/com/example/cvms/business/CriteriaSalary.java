package com.example.cvms.business;

import com.example.cvms.repository.VacancyRepository;
import com.example.cvms.services.CandidatesServices;

public class CriteriaSalary extends CriteriaBll{
    public CriteriaSalary(String vancancyId, VacancyRepository vacancyRepository, CandidatesServices candidatesServices){
        super(vancancyId, vacancyRepository,candidatesServices);
        this.criteriaType = new CriteriaSalarayImp();
    }
}

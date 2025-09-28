package com.example.cvms.business;

import java.util.Optional;

import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;

public interface VacancyDel {
    void delete(Optional<Vacancy> existingVacancy);
    
    
}  
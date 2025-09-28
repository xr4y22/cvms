package com.example.cvms.business;

import java.util.Optional;

import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.VacancyRepository;

public class VacancyUpdateImp implements VacancyUpdate {
     private VacancyRepository vacancyRepository;
    public VacancyUpdateImp(VacancyRepository vacancyRepository){
        this.vacancyRepository = vacancyRepository;
    }

    @Override
    public void update(VacancyUpdatedModel updatedVacancy){
        Optional<Vacancy> vacancy = vacancyRepository.findById(updatedVacancy.getVacancyId());
        Vacancy existingCandidate = vacancy.get();
        existingCandidate.setName(updatedVacancy.getName());
        vacancyRepository.save(existingCandidate);
    }
}

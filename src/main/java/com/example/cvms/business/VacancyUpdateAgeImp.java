package com.example.cvms.business;

import java.util.Optional;

import com.example.cvms.entity.Age;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.AgeRepository;

public class VacancyUpdateAgeImp implements VacancyUpdate {
    private AgeRepository ageRepository;
    public VacancyUpdateAgeImp(AgeRepository ageRepository){
        this.ageRepository = ageRepository;
    }
    @Override
    public void update(VacancyUpdatedModel updatedVacancy){
            Optional<Age> existingAge = ageRepository.findById(updatedVacancy.getAge().getId());
            if(existingAge.isPresent()){
                existingAge.get().setMax(updatedVacancy.getAge().getMax());
                existingAge.get().setMin(updatedVacancy.getAge().getMin());
                existingAge.get().setWeight(updatedVacancy.getAge().getWeight());
                ageRepository.save(existingAge.get());
            }
    }
}

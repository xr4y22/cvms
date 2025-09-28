package com.example.cvms.business;

import java.util.Optional;

import com.example.cvms.entity.Gender;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.GenderRepository;

public class VacancyUpdateGenderImp implements VacancyUpdate {
     private GenderRepository genderRepository;

    public VacancyUpdateGenderImp(GenderRepository genderRepository){
        this.genderRepository = genderRepository;
    }
    @Override
    public void update(VacancyUpdatedModel updatedVacancy){
           Optional<Gender> existingGender = genderRepository.findById(updatedVacancy.getGender().getId());
            if(existingGender.isPresent()){
                existingGender.get().setGender(updatedVacancy.getGender().getGender());
                existingGender.get().setWeight(updatedVacancy.getGender().getWeight());
                genderRepository.save(existingGender.get());
            }
    }
}

package com.example.cvms.business;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cvms.entity.Gender;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.GenderRepository;

@Service
public class VacancyDelGenderImp implements VacancyDel{
   // @Autowired
    private GenderRepository genderRepository;

    public VacancyDelGenderImp(GenderRepository genderRepository){
        this.genderRepository = genderRepository;
    }
    @Override
    public void delete(Optional<Vacancy> existingVacancy){
         Gender gender = existingVacancy.get().getGender() ;
            if(gender != null)
                genderRepository.deleteById(gender.getId());
    }

    
}

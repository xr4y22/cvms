package com.example.cvms.business;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.cvms.entity.Age;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.AgeRepository;
import com.example.cvms.repository.GenderRepository;

@Service
public class VacancyDelAgeImp implements VacancyDel {
    //@Autowired
    private AgeRepository ageRepository;
    public VacancyDelAgeImp(AgeRepository ageRepository){
        this.ageRepository = ageRepository;
    }
    @Override
    public void delete(Optional<Vacancy> existingVacancy){
         Age age = existingVacancy.get().getAge() ;
            if(age!=null){
                 this.ageRepository.deleteById(age.getId());
            }
               
    }
  
}

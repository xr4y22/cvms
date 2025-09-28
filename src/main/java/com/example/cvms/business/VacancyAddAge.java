package com.example.cvms.business;

import java.util.UUID;

import com.example.cvms.entity.Age;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.repository.AgeRepository;
 

public class VacancyAddAge extends VacancyAdd {
    public VacancyAddAge(VacancyModel vacancy){
        super(vacancy);
         Age age = new Age();
         age.setId(UUID.randomUUID().toString());
         age.setMax(vacancy.getAge().getMax());
         age.setMin(vacancy.getAge().getMin());
         age.setWeight(vacancy.getAge().getWeight());
         this.age = age;
    }
}

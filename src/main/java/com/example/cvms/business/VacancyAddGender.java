package com.example.cvms.business;
import java.util.UUID;
import com.example.cvms.entity.Gender;
import com.example.cvms.models.VacancyModel;


public class VacancyAddGender extends VacancyAddAge {
    public VacancyAddGender(VacancyModel vacancy){
         super(vacancy);
         Gender gender = new Gender();
         gender.setId(UUID.randomUUID().toString());
         gender.setGender(vacancy.getGender().getGender());
         gender.setWeight(vacancy.getGender().getWeight());
         this.gender= gender;
    }
}

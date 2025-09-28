package com.example.cvms.business;

import java.util.UUID;

import com.example.cvms.entity.Age;
import com.example.cvms.entity.Gender;
import com.example.cvms.entity.Salary;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.repository.AgeRepository;
import com.example.cvms.repository.GenderRepository;
import com.example.cvms.repository.SalaryRepository;
import com.example.cvms.repository.VacancyRepository;

public class VacancyAdd {
    Vacancy newVacancy;
    VacancyModel vacancy;
    VacancyRepository vacancyRepository;
    AgeRepository ageRepository;
    GenderRepository genderRepository;
    SalaryRepository salaryRepository;
    Salary salary;
    Gender gender;
    Age age;

    public VacancyAdd(VacancyModel vacancy){
         this.vacancy = vacancy;
         newVacancy = new Vacancy();
         newVacancy.setVacancyId(UUID.randomUUID().toString());
         newVacancy.setName(vacancy.getName());
    }

    public void SetAgeRepository(AgeRepository ageRepository){
        this.ageRepository = ageRepository;
    }

     public void SetGenderRepository(GenderRepository genderRepository){
        this.genderRepository = genderRepository;
    }

     public void setSalaryRepository(SalaryRepository salaryRepository){
        this.salaryRepository = salaryRepository;
    }

     public void setVacancyRepository(VacancyRepository vacancyRepository){
        this.vacancyRepository = vacancyRepository;
    }
 

    // public void save(){
    //      newVacancy.setAge(ageRepository.save(age));
    //      newVacancy.setGender(genderRepository.save(gender));
    //      newVacancy.setSalary(salaryRepository.save(salary));
         
    //      vacancyRepository.save(newVacancy);
    // }
        
}

package com.example.cvms.business;
import java.util.UUID;
import com.example.cvms.entity.Salary;
import com.example.cvms.models.VacancyModel;
 

public class VacancyAddSalary extends VacancyAddGender {
    public VacancyAddSalary(VacancyModel vacancy){
        super(vacancy);
         Salary salary = new Salary();
         salary.setId(UUID.randomUUID().toString());
         salary.setMax(vacancy.getSalary().getMax());
         salary.setMin(vacancy.getSalary().getMin());
         salary.setWeight(vacancy.getSalary().getWeight());
         this.salary = salary;
         //newVacancy.setSalary(salaryRepository.save(salary));
    }

    public void save(){
         newVacancy.setAge(ageRepository.save(age));
         newVacancy.setGender(genderRepository.save(gender));
         newVacancy.setSalary(salaryRepository.save(salary));
         vacancyRepository.save(newVacancy);
    }
}

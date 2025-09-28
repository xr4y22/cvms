package com.example.cvms.business;

import java.util.Optional;

import com.example.cvms.entity.Salary;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.SalaryRepository;

public class VacancyUpdateSalaryImp implements VacancyUpdate {
     private SalaryRepository salaryRepository;
    public VacancyUpdateSalaryImp(SalaryRepository salaryRepository){
        this.salaryRepository = salaryRepository;
    }
    @Override
    public void update(VacancyUpdatedModel updatedVacancy){
         Optional<Salary> existingSalary = salaryRepository.findById(updatedVacancy.getSalary().getId());
            if(existingSalary.isPresent()){
                existingSalary.get().setMax(updatedVacancy.getSalary().getMax());
                existingSalary.get().setMin(updatedVacancy.getSalary().getMin());
                existingSalary.get().setWeight(updatedVacancy.getSalary().getWeight());
                salaryRepository.save(existingSalary.get());
            }
    }
}

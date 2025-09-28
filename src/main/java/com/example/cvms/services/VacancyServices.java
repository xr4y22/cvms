package com.example.cvms.services;

import java.util.List;

import com.example.cvms.business.VacancyDel;
import com.example.cvms.business.VacancyUpdate;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;

public interface VacancyServices {
    List<Vacancy> getAll();
    void create(VacancyModel vacancy) ;
    void delete(String id, VacancyDel vacancyDel);
    void update(VacancyUpdatedModel updatedVacancy,VacancyUpdate vacancyUpdate);
    Vacancy getId(String id);
}

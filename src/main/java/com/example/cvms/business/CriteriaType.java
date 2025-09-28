package com.example.cvms.business;
import com.example.cvms.entity.Candidates;
import com.example.cvms.models.RankModel;
import com.example.cvms.repository.VacancyRepository;

import java.util.List;

public interface CriteriaType {
    List<RankModel> Get(List<Candidates> candidates, String vacancyID,VacancyRepository vacancyRepository);
}

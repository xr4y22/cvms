package com.example.cvms.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.cvms.models.*;
import com.example.cvms.repository.VacancyRepository;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.services.CandidatesServices;
import com.example.cvms.services.RankServices;
import com.example.cvms.business.*;

@RestController
@RequestMapping("/api")
public class RankController {
     @Autowired
     private RankServices rankServices;

      @Autowired
     private CandidatesServices candidatesServices;

     @Autowired
     private VacancyRepository vacancyRepository;

    @GetMapping("/rank/{vacancyId}")
	    public List<RankModel> get(@PathVariable String vacancyId) {
            List<List<RankModel>> list = new ArrayList<>();
            List<RankModel> listAge = new CriteriaAge(vacancyId, vacancyRepository,candidatesServices).getList();
            List<RankModel> listGender = new CriteriaGender(vacancyId, vacancyRepository,candidatesServices).getList();
            List<RankModel> listSalary = new CriteriaSalary(vacancyId, vacancyRepository,candidatesServices).getList();
 
            list.add(listGender);
            list.add(listAge);
            list.add(listSalary);

                return rankServices.ranks(list);
	}
}

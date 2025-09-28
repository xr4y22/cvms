package com.example.cvms.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.cvms.services.VacancyServices;
import org.springframework.core.env.Environment;
import com.example.cvms.business.VacancyDel;
import com.example.cvms.business.VacancyDelAgeImp;
import com.example.cvms.business.VacancyDelGenderImp;
import com.example.cvms.business.VacancyDelSalaryImp;
import com.example.cvms.business.VacancyUpdate;
import com.example.cvms.business.VacancyUpdateAgeImp;
import com.example.cvms.business.VacancyUpdateGenderImp;
import com.example.cvms.business.VacancyUpdateImp;
import com.example.cvms.business.VacancyUpdateSalaryImp;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.repository.*;

@RestController
@RequestMapping("/api")
public class VacancyController {
     @Autowired
     private VacancyServices vacancyServices;

    @Autowired
    private Environment environment;

	  @Autowired
     private AgeRepository ageRepository;

	 @Autowired
     private GenderRepository genderRepository ;

	  @Autowired
     private SalaryRepository salaryRepository ;

	   @Autowired
     private VacancyRepository vacancyRepository ;

      @GetMapping("/vacancy")
	    public List<Vacancy> find() {
	        return vacancyServices.getAll();
	}

     @PostMapping("/vacancy/create")
		public String create(@RequestBody VacancyModel vacancy) {
			try {
                if( vacancy.getAge() == null || vacancy.getSalary() == null|| vacancy.getAge() == null ){
                     throw new IllegalArgumentException("Criteria is empty");
                }

                boolean isCriteria = false;
                // for(CriteriaModel criteria : vacancy.getCriteria()){
                //    // List<String> criteriaType = Arrays.asList(environment.getProperty("env.criteria.type").toString().split(","));
				// 	List<String> criteriaCode = Arrays.asList(environment.getProperty("env.criteria.type").toString().split(","));
                //     if(criteriaCode.contains(criteria.getCriteriaCode())){
                //         isCriteria = true;
                //         break;
                //     }
                // }
                
                // if(!isCriteria){
                //      throw new IllegalArgumentException("Criteria is empty2");
                // }

               
	        	vacancyServices.create(vacancy);
				return "Vacancy have been added.";	
			} catch (Exception e) {
				return e.getMessage();
			}
			
	}

    @PostMapping("/vacancy/delete/{id}")
		public String delete(@PathVariable String id) {
			try {
				VacancyDel vacancyDelAge = new VacancyDelAgeImp(ageRepository);
				VacancyDel vacancyDelGender = new VacancyDelGenderImp(genderRepository);
				VacancyDel vacancyDelSalary = new VacancyDelSalaryImp(salaryRepository);
				vacancyServices.delete(id, vacancyDelAge);
				vacancyServices.delete(id, vacancyDelGender);
				vacancyServices.delete(id, vacancyDelSalary);
				return "Vacancy have been deleted.";
			} catch (Exception e) {
				return e.getMessage();
			}
	        
	}

    @PostMapping("/vacancy/update")
		public String update(@RequestBody VacancyUpdatedModel vacancy) {
			try {
				VacancyUpdate vacancyUpdate = new VacancyUpdateImp(vacancyRepository);
				VacancyUpdate vacancyUpdateAge = new VacancyUpdateAgeImp(ageRepository);
				VacancyUpdate vacancyUpdateGender = new VacancyUpdateGenderImp(genderRepository);
				VacancyUpdate vacancyUpdateSalary = new VacancyUpdateSalaryImp(salaryRepository);
				vacancyServices.update(vacancy, vacancyUpdate);
				vacancyServices.update(vacancy, vacancyUpdateAge);
				vacancyServices.update(vacancy, vacancyUpdateGender);
				vacancyServices.update(vacancy, vacancyUpdateSalary);
				return "Vacancy have been updated.";
			} catch (Exception e) {
				return e.getMessage();
			}
	        
	}
}

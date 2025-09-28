package com.example.cvms.business;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.cvms.entity.Salary;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.repository.SalaryRepository;

@Service
public class VacancyDelSalaryImp implements VacancyDel {
    // @Autowired
        private SalaryRepository salaryRepository;
        public VacancyDelSalaryImp(SalaryRepository salaryRepository){
        this.salaryRepository = salaryRepository;
    }
        @Override
        public void delete(Optional<Vacancy> existingVacancy){
             Salary salary = existingVacancy.get().getSalary() ;
            if(salary!=null)
                salaryRepository.deleteById(salary.getId());
        }
 
}   

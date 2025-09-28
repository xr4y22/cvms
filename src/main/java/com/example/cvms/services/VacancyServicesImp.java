package com.example.cvms.services;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.cvms.models.VacancyModel;
import com.example.cvms.models.VacancyUpdatedModel;
import com.example.cvms.entity.Vacancy;
import com.example.cvms.repository.VacancyRepository;
import com.example.cvms.repository.AgeRepository;
import com.example.cvms.repository.GenderRepository;
import com.example.cvms.repository.SalaryRepository;
import com.example.cvms.business.VacancyAddSalary;
import com.example.cvms.business.VacancyDel;
import com.example.cvms.business.VacancyUpdate;
@Service
public class VacancyServicesImp implements VacancyServices {
    @Autowired
    private VacancyRepository VacancyRepository;
 
      @Autowired
    private AgeRepository AgeRepository;

     @Autowired
    private GenderRepository GenderRepository;

      @Autowired
    private SalaryRepository SalaryRepository;

    @Override
    public List<Vacancy> getAll() {
        return VacancyRepository.findAll();
    }

     @Override
    public Vacancy getId(String id) {
        return VacancyRepository.findById(id).get();
    }

     @Override
    public void create(VacancyModel vacancy) {
        VacancyAddSalary vacancyAdd = new VacancyAddSalary(vacancy);
        vacancyAdd.SetAgeRepository(AgeRepository);
        vacancyAdd.setSalaryRepository(SalaryRepository);
        vacancyAdd.SetGenderRepository(GenderRepository);
        vacancyAdd.setVacancyRepository(VacancyRepository);
        vacancyAdd.save();
    }

    @Override
    public void delete(String id, VacancyDel vacancyDel) {
        Optional<Vacancy> existingVacancy = VacancyRepository.findById(id);
        if(existingVacancy.isPresent()){
             vacancyDel.delete(existingVacancy);
        }

        VacancyRepository.deleteById(id);
    
    }

    @Override
    public void update(VacancyUpdatedModel updatedVacancy,VacancyUpdate vacancyUpdate) {
        Optional<Vacancy> vacancy = VacancyRepository.findById(updatedVacancy.getVacancyId());
        if (vacancy.isPresent()) {
            vacancyUpdate.update(updatedVacancy);
        }
    
    }
}

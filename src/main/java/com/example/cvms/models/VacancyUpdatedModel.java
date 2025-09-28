package com.example.cvms.models;
import com.example.cvms.entity.*;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
 
import lombok.Data;
 
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VacancyUpdatedModel {
    private String vacancyId;
    private String name;
    private String detail;
    private Age age;
    private Gender gender;
    private Salary salary;
}
